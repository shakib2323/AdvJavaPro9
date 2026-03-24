<%@ page import="java.util.ArrayList,java.util.Iterator,com.pack1.DetailBean" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>View Details</title>
</head>
<body>
      <center>
      <%
      ArrayList<DetailBean> al=( ArrayList<DetailBean>)request.getAttribute("vieww");
      if(al==null||al.isEmpty())
      {
      out.println("<h1>There is no record present at the moment</h1>");
      }
      else
      {
         Iterator<DetailBean> i=al.iterator();
         while(i.hasNext())
         {
              DetailBean db=i.next();
              out.println("<h1>"+db.getName()+"   "+db.getAge()+"   "+db.getEducation()+"    "+db.getJobStatus()+"</h1>");
         }
      }
      %>
      <jsp:include page="index.html"/>
</body>
</html>