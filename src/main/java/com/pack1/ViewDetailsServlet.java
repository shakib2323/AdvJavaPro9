package com.pack1;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/view")
public class ViewDetailsServlet extends HttpServlet{
	 @Override
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		ArrayList<DetailBean>al=new ViewDetailsDAO().reterive();
		req.setAttribute("vieww",al);
		req.getRequestDispatcher("view.jsp").forward(req, res);
	}
}
