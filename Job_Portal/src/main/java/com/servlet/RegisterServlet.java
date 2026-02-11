package com.servlet;

import java.io.IOException;

import com.dao.UserDao;
import com.db.DB_Connect;
import com.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/add_User")
public class RegisterServlet  extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			String name= req.getParameter("name");
			String email =req.getParameter("email");
			String ps =req.getParameter("ps");
			String qua = req.getParameter("qua");
			
			
		
			UserDao dao = new UserDao(DB_Connect.getConn());
			User u = new User(name,email,ps,qua,"User");
			boolean f=dao.addUser(u);
			HttpSession session = req.getSession();
			if(f) {
				session.setAttribute("succMsg","Registration Successfully");
				resp.sendRedirect("signUp.jsp");
			}
			else {
				session.setAttribute("succMsg","Something wrong on server:");
				resp.sendRedirect("signUp.jsp");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
