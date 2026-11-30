package com.jobportal.servlet;

import com.jobportal.dao.ApplicationDAO;
import com.jobportal.dao.JobDAO;
import com.jobportal.model.User;
import com.jobportal.util.Params;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Candidate: apply to a job, or withdraw an application.
// The candidate id always comes from the session, never from the form.
@WebServlet("/apply")
public class ApplyServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        HttpSession session = req.getSession();
        String base = req.getContextPath();
        try {
            ApplicationDAO dao = new ApplicationDAO();
            if ("withdraw".equals(req.getParameter("action"))) {
                int appId = Params.toInt(req.getParameter("appId"), -1);
                boolean ok = dao.withdraw(appId, user.getId());
                session.setAttribute("flash", ok ? "Application withdrawn." : "Could not withdraw.");
                resp.sendRedirect(base + "/candidate/applications");
                return;
            }

            int jobId = Params.toInt(req.getParameter("jobId"), -1);
            if (new JobDAO().findById(jobId) == null) {
                session.setAttribute("flash", "Job not found.");
            } else if (dao.apply(jobId, user.getId())) {
                session.setAttribute("flash", "Applied successfully.");
            } else {
                session.setAttribute("flash", "You have already applied to this job.");
            }
            resp.sendRedirect(base + "/jobs");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
