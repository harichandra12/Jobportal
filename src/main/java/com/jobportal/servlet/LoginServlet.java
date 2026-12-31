package com.jobportal.servlet;

import com.jobportal.dao.UserDAO;
import com.jobportal.model.User;
import com.jobportal.util.PasswordUtil;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        try {
            User u = new UserDAO().findByEmail(email == null ? "" : email.trim().toLowerCase());
            if (u == null || password == null
                    || !PasswordUtil.check(password, u.getPasswordHash())) {
                req.setAttribute("error", "Invalid email or password.");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
                return;
            }
            if ("BLOCKED".equals(u.getStatus())) {
                req.setAttribute("error", "Your account is blocked.");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
                return;
            }
            // New session on login (prevents session fixation)
            HttpSession old = req.getSession(false);
            if (old != null) old.invalidate();
            HttpSession session = req.getSession(true);
            session.setAttribute("user", u);

            String base = req.getContextPath();
            switch (u.getRole()) {
                case "ADMIN":     resp.sendRedirect(base + "/admin/dashboard"); break;
                case "RECRUITER": resp.sendRedirect(base + "/recruiter/dashboard"); break;
                default:          resp.sendRedirect(base + "/candidate/dashboard");
            }
        } catch (SQLException e) {
        	 e.printStackTrace();  
            throw new ServletException(e);
            
            
            
        }
    }
}
