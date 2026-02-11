package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.dao.UserDao;
import com.db.DB_Connect;
import com.entity.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String em = req.getParameter("email");
            String ps = req.getParameter("password");

            HttpSession session = req.getSession();

            // Admin login check
            if ("admin@gmail.com".equals(em) && "admin".equals(ps)) {
                User u = new User();
                u.setEmail(em);
                u.setRole("admin");
                session.setAttribute("userobj", u);
                resp.sendRedirect("admin1.jsp");
            } else {
                // Normal user login
                UserDao dao = new UserDao(DB_Connect.getConn());
                User user = dao.login(em, ps);

                if (user != null) {
                    session.setAttribute("userobj", user);
                    resp.sendRedirect("user_View.jsp");
                } else {
                    session.setAttribute("errorMsg", "Invalid Email & Password");
                    resp.sendRedirect("login.jsp");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Something went wrong");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
        }
    }
    @WebServlet("/test")
    public class TestServlet extends HttpServlet {
        protected void doGet(HttpServletRequest req, HttpServletResponse resp)
                throws ServletException, IOException {
            resp.getWriter().println("Servlet is working!");
        }
    }
}