package com.jobportal.servlet;

import com.jobportal.dao.CompanyDAO;
import com.jobportal.dao.JobDAO;
import com.jobportal.model.Company;
import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.util.Params;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Recruiter: show the post/edit form, and create / update / delete OWN jobs
@WebServlet("/jobpost")
public class JobPostServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            int id = Params.toInt(req.getParameter("id"), -1);
            if (id > 0) {   // edit mode
                Job job = new JobDAO().findOwned(id, user.getId());
                if (job == null) {
                    req.getSession().setAttribute("flash", "Job not found.");
                    resp.sendRedirect(req.getContextPath() + "/recruiter/dashboard");
                    return;
                }
                req.setAttribute("job", job);
            }
            req.setAttribute("company", new CompanyDAO().findByRecruiter(user.getId()));
            req.getRequestDispatcher("/recruiter/post-job.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        String action = Params.clean(req.getParameter("action"));   // create | update | delete
        String flash;
        try {
            JobDAO dao = new JobDAO();
            if ("delete".equals(action)) {
                int id = Params.toInt(req.getParameter("id"), -1);
                flash = dao.delete(id, user.getId()) ? "Job deleted." : "Could not delete the job.";
            } else {
                String title = Params.clean(req.getParameter("title"));
                if (title.isEmpty()) {
                    req.getSession().setAttribute("flash", "Job title is required.");
                    resp.sendRedirect(req.getContextPath() + "/jobpost");
                    return;
                }
                Job j = new Job();
                j.setTitle(title);
                j.setDescription(Params.clean(req.getParameter("description")));
                j.setSkills(Params.clean(req.getParameter("skills")));
                j.setLocation(Params.clean(req.getParameter("location")));
                j.setSalary(Params.clean(req.getParameter("salary")));
                j.setJobType(Params.clean(req.getParameter("jobType")));

                if ("update".equals(action)) {
                    j.setId(Params.toInt(req.getParameter("id"), -1));
                    flash = dao.update(j, user.getId()) ? "Job updated." : "Could not update the job.";
                } else {
                    String companyName = Params.clean(req.getParameter("company"));
                    if (companyName.isEmpty()) companyName = user.getName();
                    Company co = new CompanyDAO()
                        .getOrCreate(user.getId(), companyName, j.getLocation());
                    j.setCompanyId(co.getId());
                    flash = dao.insert(j) ? "Job posted." : "Could not post the job.";
                }
            }
            req.getSession().setAttribute("flash", flash);
            resp.sendRedirect(req.getContextPath() + "/recruiter/dashboard");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
