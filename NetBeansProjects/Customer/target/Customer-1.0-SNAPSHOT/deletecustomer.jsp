<%-- 
    Document   : deleteCustomer
    Created on : Mar 17, 2026, 11:22:14 AM
    Author     : sathya.malli
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
         <center>
        <h2>Delete Customer</h2>
        <form action="delete" method="post">
        Name: <input name="name"><br>
        
        <input type="submit" value="Delete">
        </form>
        </center>
    </body>
</html>
