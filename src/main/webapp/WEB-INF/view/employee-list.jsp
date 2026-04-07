<%--
  Created by IntelliJ IDEA.
  User: Chien
  Date: 07/04/2026
  Time: 7:15 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>Employee List</h1>
<table class="table table-striped table-hover">
    <thead>
    <tr>
        <th>ID</th>
        <th>Full Name</th>
        <th>Department</th>
        <th>Salary</th>
        <th>Danh gia</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${list}" var="e">
        <tr>
            <td>${e.id}</td>
            <td>${e.fullName}</td>
            <td>${e.department}</td>
            <td>${e.salary}</td>
            <td>
                <c:if test="${e.salary >= 10000}">
                    <span class="badge badge-success">Muc luong cao</span>
                </c:if>
                <c:if test="${e.salary < 10000}">
                    <span class="badge badge-danger">Muc luong co ban</span>
                </c:if>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
