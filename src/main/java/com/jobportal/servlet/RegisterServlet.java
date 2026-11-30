package com.jobportal.servlet;

import com.jobportal.dao.UserDAO;
import com.jobportal.model.User;
import com.jobportal.util.PasswordUtil;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String role = req.getParameter("role");

        // Only these two roles can self-register
        if (!"CANDIDATE".equals(role) && !"RECRUITER".equals(role)) {
            role = "CANDIDATE";
        }
        if (name == null || email == null || password == null
                || password.length() < 6) {
            req.setAttribute("error", "Fill all fields (password min 6 chars).");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }

        User u = new User();
        u.setName(name.trim());
        u.setEmail(email.trim().toLowerCase());
        u.setPasswordHash(PasswordUtil.hash(password));
        u.setRole(role);

        try {
            new UserDAO().register(u);
            resp.sendRedirect(req.getContextPath() + "/login.jsp?registered=1");
        } catch (SQLException e) {
            req.setAttribute("error", "Email already registered.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
        }
    }
}