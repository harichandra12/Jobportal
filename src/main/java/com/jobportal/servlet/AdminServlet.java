package com.jobportal.servlet;

import com.jobportal.dao.CandidateDAO;
import com.jobportal.dao.JobDAO;
import com.jobportal.dao.UserDAO;
import com.jobportal.util.FileStore;
import com.jobportal.util.Params;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Admin: manage users (block / unblock / delete) and remove jobs
@WebServlet("/admin/users")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("users", new UserDAO().listAll());
            req.setAttribute("jobs", new JobDAO().listAll());
            req.getRequestDispatcher("/admin/manage.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = Params.clean(req.getParameter("action"));
        int id = Params.toInt(req.getParameter("id"), -1);
        String flash;
        try {
            switch (action) {
                case "block":
                    flash = new UserDAO().setStatus(id, "BLOCKED") ? "User blocked." : "Could not block this user.";
                    break;
                case "unblock":
                    flash = new UserDAO().setStatus(id, "ACTIVE") ? "User unblocked." : "Could not unblock this user.";
                    break;
                case "deleteUser": {
                    String resume = new CandidateDAO().getProfile(id).getResumePath();
                    boolean deleted = new UserDAO().delete(id);
                    if (deleted) FileStore.delete(resume);   // remove their resume file too
                    flash = deleted ? "User deleted." : "Could not delete this user.";
                    break;
                }
                case "deleteJob":
                    flash = new JobDAO().deleteAny(id) ? "Job removed." : "Could not remove the job.";
                    break;
                default:
                    flash = "Unknown action.";
            }
            req.getSession().setAttribute("flash", flash);
            resp.sendRedirect(req.getContextPath() + "/admin/users");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
