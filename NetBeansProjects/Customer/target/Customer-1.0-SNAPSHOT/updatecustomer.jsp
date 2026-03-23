<%-- 
    Document   : updateCustomer
    Created on : Mar 17, 2026, 11:25:37 AM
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
        <h2>Update Customer</h2>
        <form action="update" method="post">
        Name: <input name="name"><br>
        New Email: <input name="email"><br>
        <input type="submit" value="Update">
        </form>
        </center>
    </body>
</html>
