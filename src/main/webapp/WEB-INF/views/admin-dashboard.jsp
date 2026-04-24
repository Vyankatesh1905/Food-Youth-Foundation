<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="/assets/css/app.css"/>
</head>
<body>
<div class="layout">
    <jsp:include page="sidebar.jsp"/>
    <main class="main">
        <div class="topbar"><div>Premium Admin Dashboard</div></div>
        <section class="grid">
            <div class="card"><div class="muted">Total Donations</div><div class="kpi">${totalDonations}</div></div>
            <div class="card"><div class="muted">Pending Donations</div><div class="kpi">${pendingDonations}</div></div>
            <div class="card"><div class="muted">Total NGOs</div><div class="kpi">${totalNgos}</div></div>
            <div class="card"><div class="muted">Total Volunteers</div><div class="kpi">${totalVolunteers}</div></div>
            <div class="card"><div class="muted">Food Waste Analytics</div><div class="kpi">${foodWasteReduced}</div></div>
        </section>
        <section class="row">
            <div class="card"><div class="widget-title">Monthly Chart</div><div class="chart-box"><canvas id="monthlyChart"></canvas></div></div>
            <div class="card"><div class="widget-title">Food Categories</div><div class="chart-box"><canvas id="categoryChart"></canvas></div></div>
        </section>
        <section class="row">
            <div class="card"><div class="widget-title">Real-time Notifications</div><c:forEach var="n" items="${notifications}"><div class="notify">${n.message}</div></c:forEach></div>
            <div class="card"><div class="widget-title">Quick Actions</div><a href="/admin/manage-users"><button class="btn" style="margin-top:10px;">Manage Users</button></a><a href="/admin/manage-donations"><button class="btn" style="margin-top:10px;">Manage Donations</button></a><a href="/admin/export/pdf"><button class="btn" style="margin-top:10px;">Export PDF</button></a></div>
        </section>
    </main>
</div>
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
<script src="/assets/js/chart-loader.js"></script>
</body>
</html>
