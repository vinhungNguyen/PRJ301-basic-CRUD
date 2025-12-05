<%-- 
    Document   : create
    Created on : Dec 5, 2025, 6:14:44 PM
    Author     : vinhung
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Add new student</h1>

        <form method="POST" action="main">
            Full name: <input type="text" name="name" value="" /><br>
            Male <input type="radio" name="gender" value="male" />
            Female <input type="radio" name="gender" value="female" /><br>
            Date of birth: <input type="text" name="dob" value="" /><br>
            Email: <input type="text" name="email" value="" /><br>
            Phone: <input type="text" name="phone" value="" /><br>
            <input type="submit" value="ADD NEW" />
        </form>
    </body>
</html>
