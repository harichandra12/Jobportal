package com.jobportal.servlet;

import com.jobportal.dao.ApplicationDAO;
import com.jobportal.dao.CandidateDAO;
import com.jobportal.model.User;
import com.jobportal.util.FileStore;
import com.jobportal.util.Params;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Opens a resume PDF.
//  - Candidate: only their own resume
//  - Recruiter: only candidates who applied to one of THEIR jobs
//  - Admin: any resume
@WebServlet("/resume")
public class ResumeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        String role = user.getRole();
        int candidateId = Params.toInt(req.getParameter("userId"), -1);
        try {
            boolean allowed;
            if ("CANDIDATE".equals(role)) {
                candidateId = user.getId();        // always their own, ignore the parameter
                allowed = true;
            } else if ("RECRUITER".equals(role)) {
                allowed = new ApplicationDAO().recruiterCanView(user.getId(), candidateId);
            } else {
                allowed = "ADMIN".equals(role);
            }
            if (!allowed) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
                return;
            }

            Path file = FileStore.resolve(new CandidateDAO().getProfile(candidateId).getResumePath());
            if (file == null || !Files.exists(file)) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "No resume uploaded");
                return;
            }
            resp.setContentType("application/pdf");
            resp.setHeader("Content-Disposition", "inline; filename=\"resume-" + candidateId + ".pdf\"");
            resp.setHeader("X-Content-Type-Options", "nosniff");
            Files.copy(file, resp.getOutputStream());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
