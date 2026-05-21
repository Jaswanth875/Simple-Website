package com.sample;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class GmailRegister extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter out = response.getWriter();
		
		String name = request.getParameter("tbname");
		String pass = request.getParameter("tbpas");
		
		out.println(name);
		out.println(pass);
		
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/JEEDEC2025","root","Naidu@123");
			
			PreparedStatement pst = null;
			
			pst = con.prepareStatement("INSERT INTO GMAIL VALUES(?,?) ");
			
			pst.setNString(1, name);
			pst.setNString(2, pass);
			
			
			int rowsEffected = pst.executeUpdate();
			System.out.println(rowsEffected);
			
			pst.close();
			con.close();
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		response.sendRedirect("login.html");
		
		
		
	}

}


		









	



