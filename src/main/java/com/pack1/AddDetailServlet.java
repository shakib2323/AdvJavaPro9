package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/self")
public class AddDetailServlet extends HttpServlet {
    
	protected void service(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		DetailBean db=new DetailBean();
		db.setName(req.getParameter("name"));
		db.setAge(req.getParameter("age"));
		db.setEducation(req.getParameter("edu"));
		db.setJobStatus(req.getParameter("js"));
		int rowCount=new DetailDAO().insertData(db);
		if(rowCount>0)
		{
			req.setAttribute("Data","Data Inserted");
			req.getRequestDispatcher("Display.jsp").forward(req, res);
		}
		else
		{
			throw new RuntimeException("Data Not Inserted");
		}
		
	}
	
}
