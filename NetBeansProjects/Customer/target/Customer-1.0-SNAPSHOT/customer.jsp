<%-- 
    Document   : customer
    Created on : Mar 16, 2026, 10:41:38 AM
    Author     : sathya.malli
--%>

<%@page import="com.mycompany.customer.Customer.Customer"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.mycompany.model.Customer" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    <center>

      <br>
        <h2>Customer List</h2>
        <table border="1">
        <tr><th>ID</th><th>Name</th><th>Email</th></tr>

        <%
        List<Customer> list = (List<Customer>)request.getAttribute("list");
        for(Customer s : list){
        %>
        <tr>
        <td><%=s.getId()%></td>
        <td><%=s.getName()%></td>
        <td><%=s.getEmail()%></td>
        </tr>
        <% } %>

        </table>
    </center>
    </body>
</html>
