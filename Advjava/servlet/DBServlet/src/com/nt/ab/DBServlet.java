package com.nt.ab;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



public class DBServlet extends HttpServlet {
	Connection con;
	PreparedStatement ps;
	public void init() {
		try {
			//register jdbc driver
			Class.forName("oracle.jdbc.driver.OracleDriver");
			//Establish the connection
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
			//create jdbc PreparedStatement object
			ps=con.prepareStatement("select empno,ename,job,sal from emp where empno=?");
		}//try
		catch(Exception e)
		{
			e.printStackTrace();
		}//init()
	}
		public void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
		{
			try {
				//General settings
				PrintWriter pw=res.getWriter();
				res.setContentType("text/html");
				//read from data
				int no=Integer.parseInt(req.getParameter("teno"));
				//set param value to sql Query
				ps.setInt(1,no);
				//execute the sql query
				ResultSet rs=ps.executeQuery();
				//Process the Resultset
				if(rs.next())
				{
					pw.println("<br>Employee no :"+rs.getInt(1));
					pw.println("<br>Employee name :"+rs.getString(2));
					pw.println("<br>Employee Desg :"+rs.getString(3));
					pw.println("<br>Employee Salary :"+rs.getFloat(4));
				}//if
				else
				{
					pw.println("<br>No Employee Found");
				}
				}//try
			catch(Exception e)
			{
				e.printStackTrace();
			}//doGet(-,-)
			
		}
		public void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
		{
			doGet(req,res);
			
		}//doPost(-,-)
		public void destroy() {
			//close JDBC objects
			try {
				if(ps!=null)
					ps.close();
			}//try
			catch(Exception e) {
				e.printStackTrace();
			}
			try {
				if(con!=null)
					con.close();
			}//try
			catch(Exception e) {
				e.printStackTrace();
			}
		}//destroy
		
}//class
	
