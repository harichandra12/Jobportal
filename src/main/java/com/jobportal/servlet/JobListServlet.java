package com.jobportal.servlet;

import com.jobportal.dao.ApplicationDAO;
import com.jobportal.dao.JobDAO;
import com.jobportal.model.User;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Any logged-in user: search and list jobs
@WebServlet("/jobs")
public class JobListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            req.setAttribute("jobs",
                new JobDAO().search(req.getParameter("keyword"), req.getParameter("location")));
            if ("CANDIDATE".equals(user.getRole())) {
                req.setAttribute("appliedIds", new ApplicationDAO().appliedJobIds(user.getId()));
            }
            req.getRequestDispatcher("/jobs.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
