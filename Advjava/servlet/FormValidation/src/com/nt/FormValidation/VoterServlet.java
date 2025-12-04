package com.nt.FormValidation;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class VoterServlet extends HttpServlet {
	public void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		PrintWriter pw=null;
		String name=null,tage=null,vstatus=null;
		int age=0;
		//get PrintWriter
		pw=res.getWriter();
		//set response content Type
		res.setContentType("text/html");
		//read form data from the form page
		name=req.getParameter("pname");
		tage=req.getParameter("page");
		
		vstatus=req.getParameter("vflag"); //get client side validation status
		if(vstatus.equals("no")) //if client side validations are not done
		{
			//Server form validation logic
			if(name.equals("") || name==null || name.length()==0)
			{
				pw.println("<font color=red>Person name is mandatory</font>");
				return;
			}
			if(tage.equals("") || tage==null || tage.length()==0)
			{
				pw.println("<font color=red>Person age is mandatory</font>");
				return;
			}
			else //to check whether age is numeric value or not
			{
				try {
					//convert given value to numeric value
					age=Integer.parseInt(tage);
				}
				catch(NumberFormatException nfe)
				{
					pw.println("<font color=red>Age must be numeric value</font>");
					return;
				}
			}//else
			System.out.println("Server Side validations completed");
		}
		else { //when client side validations are done
			age=Integer.parseInt(tage);
		}
		//write request processing logic/B.logic
		if(age>=18)
			pw.println("<h1><font color='green'>"+name+"You are eligible for voting</font></h1>");
		else
			pw.println("<h1><font color='red'>"+name+"You are eligible not for voting</font></h1>");
		pw.close();
		
	}
	public void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		System.out.println("VoterServlet:doPost(-,-)");
		doGet(req,res);
	}

}
