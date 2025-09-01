package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/register")

public class registerservlet extends HttpServlet{
	private static final String query="INSERT INTO bookdata(BOOKNAME,BOOKEDITION,BOOKPRICE)VALUES(?,?,?)";
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		PrintWriter out=resp.getWriter();
		resp.setContentType("text/html");
		String bookname=req.getParameter("bookName");
		String bookedition=req.getParameter("bookEdition");
		float bookPrice = Float.parseFloat(req.getParameter("bookPrice"));

		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
		} 
		catch (ClassNotFoundException cnf)
		{
			cnf.printStackTrace();
		}
		try {
			Connection con=DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/book","root","Sahil@123#");
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, bookname);
			ps.setString(2, bookedition);
			ps.setFloat(3, bookPrice);
			int count=ps.executeUpdate();
			 if (count == 1) {
	                resp.sendRedirect("success.html"); // Redirect to the success page
	            } else {
	                // If not registered, display an error message
	                out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'><title>Registration Failed</title><script src='https://cdn.tailwindcss.com'></script></head><body class='flex items-center justify-center min-h-screen bg-gray-100'><div class='bg-white p-8 rounded-lg shadow-md text-center'><h1 class='text-2xl font-bold text-red-600 mb-4'>Registration Failed</h1><p class='text-gray-700'>Book could not be registered. Please try again.</p><a href='home.html' class='mt-4 inline-block bg-blue-500 hover:bg-blue-600 text-white font-semibold py-2 px-4 rounded-lg'>Go Home</a></div></body></html>");
	            }
			
		} catch (SQLException se) 
		{   
			se.printStackTrace();
			out.println("<h1>"+se.getMessage()+"</h1>");
		}
		
	}
		
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}

}

