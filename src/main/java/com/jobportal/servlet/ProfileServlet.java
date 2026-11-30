package com.jobportal.servlet;

import com.jobportal.dao.CandidateDAO;
import com.jobportal.model.User;
import com.jobportal.util.FileStore;
import com.jobportal.util.Params;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Candidate: view and edit own profile (skills, experience) and upload a PDF resume.
// The profile form must use enctype="multipart/form-data".
@MultipartConfig(maxFileSize = 2 * 1024 * 1024, maxRequestSize = 3 * 1024 * 1024)
@WebServlet("/candidate/profile")
public class ProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            req.setAttribute("profile", new CandidateDAO().getProfile(user.getId()));
            req.getRequestDispatcher("/candidate/profile.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        HttpSession session = req.getSession();
        try {
            CandidateDAO dao = new CandidateDAO();
            dao.saveProfile(user.getId(),
                Params.clean(req.getParameter("skills")),
                Params.clean(req.getParameter("experience")));

            String msg = "Profile saved.";
            Part file = req.getPart("resume");
            if (file != null && file.getSize() > 0) {
                String oldName = dao.getProfile(user.getId()).getResumePath();
                String newName = FileStore.savePdf(file);   // validates PDF and size
                dao.saveResume(user.getId(), newName);
                FileStore.delete(oldName);                  // remove the previous resume file
                msg = "Profile and resume saved.";
            }
            session.setAttribute("flash", msg);
        } catch (IllegalArgumentException e) {
            session.setAttribute("flash", e.getMessage());
        } catch (IllegalStateException e) {
            session.setAttribute("flash", "File too large (max 2 MB).");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/candidate/profile");
    }
}
