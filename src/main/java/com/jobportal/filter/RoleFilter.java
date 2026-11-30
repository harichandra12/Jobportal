package com.jobportal.filter;

import com.jobportal.model.User;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;

@WebFilter(urlPatterns = {"/candidate/*", "/recruiter/*", "/admin/*",
                          "/jobs", "/jobs.jsp", "/resume",
                          "/apply", "/jobpost", "/applicants", "/status"})
public class RoleFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String path = req.getServletPath();
        String role = user.getRole();
        boolean allowed =
            role.equals("ADMIN")
            || path.equals("/jobs") || path.equals("/jobs.jsp")   // any logged-in user
            || path.equals("/resume")   // ResumeServlet checks who may open which resume
            || (path.startsWith("/candidate") && role.equals("CANDIDATE"))
            || (path.equals("/apply") && role.equals("CANDIDATE"))
            || (path.startsWith("/recruiter") && role.equals("RECRUITER"))
            || ((path.equals("/jobpost") || path.equals("/applicants")
                 || path.equals("/status")) && role.equals("RECRUITER"));

        if (allowed) chain.doFilter(request, response);
        else resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
    }
}
