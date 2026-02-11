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
@WebServlet("/update")
public class UpdateJobServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			int id = Integer.parseInt(req.getParameter("id"));
			String title =req.getParameter("title");
			String location=req.getParameter("location");
			String category = req.getParameter("category");
			String status = req.getParameter("status");
			String desc =req.getParameter("desc");
			
			Job j = new Job();
			j.setId(id);
            j.setTitle(title);
            j.setDescription(desc);
            j.setLocation(location);
            j.setStatus(status);
            j.setCategory(category);
            HttpSession session = req.getSession();
            JobDao jobDao = new JobDao(DB_Connect.getConn());
            boolean f = jobDao.updateJob(j);
            if (f) {
                session.setAttribute("succMsg", "Job update successfully...");
                resp.sendRedirect("view.jsp");
            } else {
                session.setAttribute("succMsg", "Something went wrong on server...");
                resp.sendRedirect("view.jsp");
            }
           // redirect back to your JSP form

        } catch (Exception e) {
            e.printStackTrace();
        }
            
		
	}}


