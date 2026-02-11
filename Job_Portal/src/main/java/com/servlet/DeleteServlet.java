package com.servlet;

import java.io.IOException;

import com.dao.JobDao;
import com.db.DB_Connect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/delete")
public class DeleteServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
	try {
		int id = Integer.parseInt(req.getParameter("id"));
		JobDao dao = new JobDao(DB_Connect.getConn());
		boolean f=dao.deleteJob(id);
		
		HttpSession session = req.getSession();
         if (f) {
             session.setAttribute("succMsg", "Job Delete successfully...");
             resp.sendRedirect("view.jsp");
         } else {
             session.setAttribute("succMsg", "Something went wrong on server...");
             resp.sendRedirect("view.jsp");
         }
          // redirect back to your JSP form

     } catch (Exception e) {
         e.printStackTrace();
     }
	
	}

}
