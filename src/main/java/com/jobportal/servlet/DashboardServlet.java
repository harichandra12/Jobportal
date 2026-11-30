package com.jobportal.servlet;

import com.jobportal.dao.*;
import com.jobportal.model.Application;
import com.jobportal.model.Job;
import com.jobportal.model.User;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Loads the data for the three dashboards, then forwards to the JSP
@WebServlet({"/candidate/dashboard", "/recruiter/dashboard", "/admin/dashboard"})
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        String path = req.getServletPath();
        try {
            if (path.equals("/candidate/dashboard")) {
                List<Application> apps = new ApplicationDAO().listByCandidate(user.getId());
                int shortlisted = 0, rejected = 0;
                for (Application a : apps) {
                    if ("SHORTLISTED".equals(a.getStatus())) shortlisted++;
                    else if ("REJECTED".equals(a.getStatus())) rejected++;
                }
                req.setAttribute("applications", apps);
                req.setAttribute("totalApplied", apps.size());
                req.setAttribute("shortlisted", shortlisted);
                req.setAttribute("rejected", rejected);
                req.setAttribute("profile", new CandidateDAO().getProfile(user.getId()));
                req.getRequestDispatcher("/candidate/dashboard.jsp").forward(req, resp);

            } else if (path.equals("/recruiter/dashboard")) {
                List<Job> jobs = new JobDAO().listByRecruiter(user.getId());
                int totalApplicants = 0;
                for (Job j : jobs) totalApplicants += j.getApplicantCount();
                req.setAttribute("jobs", jobs);
                req.setAttribute("activeJobs", jobs.size());
                req.setAttribute("totalApplicants", totalApplicants);
                req.setAttribute("shortlisted",
                    new ApplicationDAO().countShortlistedForRecruiter(user.getId()));
                req.getRequestDispatcher("/recruiter/dashboard.jsp").forward(req, resp);

            } else {
                req.setAttribute("totalUsers", new UserDAO().count());
                req.setAttribute("totalJobs", new JobDAO().count());
                req.setAttribute("totalApplications", new ApplicationDAO().count());
                req.setAttribute("users", new UserDAO().listAll());
                req.getRequestDispatcher("/admin/dashboard.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
