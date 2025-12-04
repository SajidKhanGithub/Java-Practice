package com.htm2serv;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Calendar;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class WishServlet extends HttpServlet {
	public void service(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		PrintWriter pw=null;
		Calendar calendar = null;
		int h=0;
		pw=res.getWriter();
		//set content type
		res.setContentType("text/html");
		calendar = Calendar.getInstance();
		h=calendar.get(Calendar.HOUR_OF_DAY);
		//generate wishmessage
		if(h<=12)
			pw.println("Good morning");
		else if(h<=17)
			pw.println("Good afternoon");
		else if(h<=20)
			pw.println("Good evening");
		else
			pw.println("Good night");
		//generate hyperlink
		pw.println("<br><a href='http://localhost:3030/HtmltoServletComm/page.html'>home</a>");
		pw.close();
		
		
	}

}
