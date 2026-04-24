<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Donations</title>
    <link rel="stylesheet" href="/assets/css/app.css"/>
</head>
<body>
<div class="layout">
    <jsp:include page="sidebar.jsp"/>
    <main class="main">
        <div class="topbar"><div>Manage Donations</div></div>
        <section class="row">
            <div class="card">
                <div class="widget-title">Donations</div>
                <table>
                    <tr><th>Donation ID</th><th>Donor Name</th><th>Food Name</th><th>Quantity</th><th>City</th><th>Pickup Date</th><th>NGO Preference</th><th>Status</th></tr>
                    <c:forEach var="d" items="${donations}">
                        <tr>
                            <td>${d.id}</td>
                            <td>${d.donorName}</td>
                            <td>${d.foodName}</td>
                            <td>${d.quantity}</td>
                            <td>${d.city}</td>
                            <td>${d.pickupDate}</td>
                            <td>${d.ngoPreference}</td>
                            <td>${d.status}</td>
                        </tr>
                    </c:forEach>
                </table>
            </div>
        </section>
    </main>
</div>
</body>
</html>
