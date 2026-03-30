package com.voting.servlet;

import com.voting.dao.AppUserDAO;
import com.voting.model.AppUser;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private AppUserDAO userDAO = new AppUserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // Отладочный вывод
        System.out.println("=== LOGIN ATTEMPT ===");
        System.out.println("Username: " + username);
        System.out.println("Password entered: " + password);

        AppUser user = userDAO.findByUsername(username);
        if (user != null) {
            System.out.println("User found in DB, stored password: '" + user.getPassword() + "'");
            if (user.getPassword().equals(password)) {
                HttpSession session = req.getSession();
                session.setAttribute("user", user);
                System.out.println("Login SUCCESS! Redirecting to home page.");
                resp.sendRedirect(req.getContextPath() + "/");
                return;
            } else {
                System.out.println("Password mismatch!");
            }
        } else {
            System.out.println("User not found in DB.");
        }

        req.setAttribute("error", "Invalid username or password");
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }
}