package com.jobportal.servlet;

import com.jobportal.dao.ApplicationDAO;
import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.util.Params;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Recruiter: applicants of one of OWN jobs
@WebServlet("/applicants")
public class ApplicantsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            int jobId = Params.toInt(req.getParameter("jobId"), -1);
            Job job = new JobDAO().findOwned(jobId, user.getId());
            if (job == null) {
                req.getSession().setAttribute("flash", "Job not found.");
                resp.sendRedirect(req.getContextPath() + "/recruiter/dashboard");
                return;
            }
            req.setAttribute("job", job);
            req.setAttribute("applications", new ApplicationDAO().listByJob(jobId, user.getId()));
            req.getRequestDispatcher("/recruiter/applicants.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
