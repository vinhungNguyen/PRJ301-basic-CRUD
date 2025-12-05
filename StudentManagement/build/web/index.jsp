<%-- 
    Document   : index
    Created on : Dec 5, 2025, 1:19:43 AM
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
        <h1>Hello World!</h1>

        <a href="create.jsp">Create new User</a>

        <table border="1">
            <thead>
                <tr>
                    <th>Full Name</th>
                    <th>Gender</th>
                    <th>Date of birth</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="user" items="${requestScope.listUsers}">
                    <tr>          
                        <td>${user.fullName}</td>
                        <td>${user.gender}</td>
                        <td>${user.date}</td>
                        <td>${user.email}</td>
                        <td>${user.phone}</td>
                        <td>
                            <a href="update?userId=${user.id}">Update</a>
                            <a href="remove?userId=${user.id}">Remove</a>
                        </td>

                    </tr>  
                </c:forEach>

            </tbody>
        </table>


    </body>
</html>
