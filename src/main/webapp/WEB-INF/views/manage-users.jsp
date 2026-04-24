<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Users</title>
    <link rel="stylesheet" href="/assets/css/app.css"/>
</head>
<body>
<div class="layout">
    <jsp:include page="sidebar.jsp"/>
    <main class="main">
        <div class="topbar"><div>Manage Users</div></div>
        <section class="row">
            <div class="card">
                <div class="widget-title">Users</div>
                <table>
                    <tr><th>Name</th><th>Email</th><th>Role</th><th>City</th><th>Phone</th><th>Created Date</th></tr>
                    <c:forEach var="u" items="${users}">
                        <tr>
                            <td>${u.fullName}</td>
                            <td>${u.email}</td>
                            <td>${u.role}</td>
                            <td>${u.city}</td>
                            <td>${u.phone}</td>
                            <td>${u.createdAt}</td>
                        </tr>
                    </c:forEach>
                </table>
            </div>
        </section>
    </main>
</div>
</body>
</html>
