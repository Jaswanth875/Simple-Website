package com.sample;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginGmail extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		
		String user = request.getParameter("tbuser");
		String password = request.getParameter("tbpass");
		
		
		
	
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/JEEDEC2025","root","Naidu@123");
			
			PreparedStatement pst = con.prepareStatement("SELECT * FROM GMAIL WHERE USERNAME=?");
			pst.setString(1, user);
			
			ResultSet rst = pst.executeQuery();
			
			if(rst.next()) {
			      String pass = rst.getString("USERPASSWORD");
			      
			      if(pass.equals(password)) {
			    	  response.sendRedirect("home.jsp");
			      }
			      
			      else {
			    	  response.sendRedirect("error.html");
			      }
			}
			
			rst.close();
			pst.close();
			con.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}	


}
