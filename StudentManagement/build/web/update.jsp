<%-- 
    Document   : update
    Created on : Dec 5, 2025, 9:04:56 PM
    Author     : vinhung
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>UPDATE USER</h1>
        <form method="POST" action="update">
            <input type="text" name="id" value="${requestScope.user.id}" hidden />
            Full name: <input type="text" name="name" value="${requestScope.user.fullName}" /><br>
            Male <input type="radio" name="gender" value="male" checked />
            Female <input type="radio" name="gender" value="female" /><br>
            Date of birth: <input type="text" name="dob" value="${requestScope.user.date}" /><br>
            Email: <input type="text" name="email" value="${requestScope.user.email}" /><br>
            Phone: <input type="text" name="phone" value="${requestScope.user.phone}" /><br>
            <input type="submit" value="UPDATE USER" />
        </form>
    </body>
</html>
