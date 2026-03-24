<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
       <center>
       <h1>
       <%
       String data=(String)request.getAttribute("Data");
       out.println(data+"<br><br>");
       %>
       <a href="self.html">Add Your Details</a><br><br>
       <a href="view">View Your Details</a><br><br>
       </h1>
</body>
</html>