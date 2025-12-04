package com.htm2serv;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Calendar;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class VoterSrv extends HttpServlet {
	public void service(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		PrintWriter pw=null;
		String name=null,tage = null;
		int age=0;
		pw=res.getWriter();
		//set content type
		res.setContentType("text/html");
		//get request parameter values(form data)
		name=req.getParameter("name");
		tage=req.getParameter("age");
		//age=Integer.parseInt(age);
		
		if(age>=18)
			pw.println("<h1 style='color:green'>"+name+"You are eligible for voting</h1>");
		else
			pw.println("<h1 style='color:red'>"+name+"You are not eligible for voting</h1>");
		//generate hyperlink
		pw.println("<a href='input.html'><img src='james.jpg'></a>");
		pw.close();
		
		
	}

}
