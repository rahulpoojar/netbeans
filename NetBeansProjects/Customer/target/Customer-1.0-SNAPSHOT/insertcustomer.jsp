<%-- 
    Document   : insertCustomer
    Created on : Mar 17, 2026, 9:47:43 AM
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
        <h2>Add Customer</h2>
        <form action="insert" method="post">
        Name: <input name="name"><br>
        Email: <input name="email"><br>
        <input type="submit" value="Save">
        </form>
        </center>
    </body>
</html>
