<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Analytics Dashboard</title>
    <link rel="stylesheet" href="/assets/css/app.css"/>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <script src="/assets/js/chart-loader.js"></script>
</head>
<body>
<div class="layout">
    <jsp:include page="sidebar.jsp"/>
    <main class="main">
        <div class="topbar"><div>Analytics Dashboard</div></div>
        <div class="row">
            <div class="card"><div class="widget-title">Donation Trends</div><div class="chart-box"><canvas id="monthlyChart"></canvas></div></div>
            <div class="card"><div class="widget-title">Food Categories</div><div class="chart-box"><canvas id="categoryChart"></canvas></div></div>
        </div>
    </main>
</div>
</body>
</html>
