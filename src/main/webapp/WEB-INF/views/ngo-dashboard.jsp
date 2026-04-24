<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>NGO Dashboard</title>
    <link rel="stylesheet" href="/assets/css/app.css"/>
</head>
<body>
<div class="layout">
    <jsp:include page="sidebar.jsp"/>
    <main class="main">
        <div class="topbar"><div>NGO Dashboard</div></div>
        <section class="grid">
            <div class="card"><div class="muted">Available Donations</div><div class="kpi">${availableDonations.size()}</div></div>
            <div class="card"><div class="muted">Accept Donation</div><div class="kpi">${acceptedCount}</div></div>
            <div class="card"><div class="muted">Reject Donation</div><div class="kpi">${rejectedCount}</div></div>
            <div class="card"><div class="muted">Volunteer Assignment</div><div class="kpi">${availableDonations.size()}</div></div>
        </section>
        <div class="row">
            <div class="card">
                <div class="widget-title">Pickup Tracking</div>
                <table><tr><th>ID</th><th>Food</th><th>Qty</th><th>City</th></tr>
                    <c:forEach var="d" items="${availableDonations}">
                        <tr><td>${d.id}</td><td>${d.foodName}</td><td>${d.quantity}</td><td>${d.city}</td></tr>
                    </c:forEach>
                </table>
            </div>
            <div class="card"><div class="widget-title">Food Categories</div><div class="chart-box"><canvas id="categoryChart"></canvas></div></div>
        </div>
    </main>
</div>
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
<script src="/assets/js/chart-loader.js"></script>
</body>
</html>
