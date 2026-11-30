package com.jobportal.servlet;

import com.jobportal.dao.ApplicationDAO;
import com.jobportal.model.User;
import com.jobportal.util.Params;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Recruiter: shortlist or reject an applicant of OWN job
@WebServlet("/status")
public class StatusUpdateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        String status = Params.clean(req.getParameter("status"));
        int appId = Params.toInt(req.getParameter("appId"), -1);
        int jobId = Params.toInt(req.getParameter("jobId"), -1);
        try {
            if (!"SHORTLISTED".equals(status) && !"REJECTED".equals(status)) {
                req.getSession().setAttribute("flash", "Invalid status.");
            } else if (new ApplicationDAO().updateStatus(appId, status, user.getId())) {
                req.getSession().setAttribute("flash", "Status updated to " + status + ".");
            } else {
                req.getSession().setAttribute("flash", "Could not update the status.");
            }
            resp.sendRedirect(req.getContextPath() + "/applicants?jobId=" + jobId);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
