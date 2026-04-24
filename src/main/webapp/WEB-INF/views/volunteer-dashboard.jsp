<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Volunteer Dashboard</title>
    <link rel="stylesheet" href="/assets/css/app.css"/>
</head>
<body>
<div class="layout">
    <jsp:include page="sidebar.jsp"/>
    <main class="main">
        <div class="topbar"><div>Volunteer Dashboard</div></div>
        <section class="row">
            <div class="card">
                <div class="widget-title">Assigned Pickup List</div>
                <table><tr><th>ID</th><th>Donation ID</th><th>Volunteer ID</th><th>ETA</th></tr>
                    <c:forEach var="p" items="${assignedPickups}">
                        <tr><td>${p.id}</td><td>${p.donationId}</td><td>${p.volunteerId}</td><td>${p.eta}</td></tr>
                    </c:forEach>
                </table>
                <h4>Delivery Confirmation</h4>
                <button class="btn" type="button" onclick="window.location.reload()">Refresh Status</button>
                <h4>QR Verification</h4>
                <div class="chart-box">Verification available in assignment QR records</div>
            </div>
            <div class="card">
                <div class="widget-title">Pickup Route</div>
                <div class="map-box">Route data visible via assignment records</div>
            </div>
        </section>
    </main>
</div>
</body>
</html>
