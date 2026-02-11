package com.servlet;

import java.io.IOException;

import com.dao.JobDao;
import com.db.DB_Connect;
import com.entity.Job;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/add_job")
public class AddPostServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // Get form parameters
            String title = req.getParameter("title");
            String location = req.getParameter("location");
            String category = req.getParameter("category");
            String status = req.getParameter("status");
            String desc = req.getParameter("desc");

            // Create Job object and set values
            Job j = new Job();
            j.setTitle(title);
            j.setCategory(category);
            j.setDescription(desc);
            j.setLocation(location);
            j.setStatus(status);

            // DAO call
            JobDao dao = new JobDao(DB_Connect.getConn());
            boolean f = dao.addJob(j);

            HttpSession session = req.getSession();
            if (f) {
                session.setAttribute("succMsg", "Job post successfully...");
            } else {
                session.setAttribute("succMsg", "Something went wrong on server...");
            }
            resp.sendRedirect("add.jsp"); // redirect back to your JSP form

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}