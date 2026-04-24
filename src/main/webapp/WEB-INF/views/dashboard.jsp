<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Donor Dashboard - Food Youth Foundation</title>
    <link rel="stylesheet" href="/assets/css/app.css"/>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"/>
    <script defer src="/assets/js/app.js"></script>
</head>
<body>
<div class="layout">
    <jsp:include page="sidebar.jsp"/>
    <main class="main">
        <div class="topbar">
            <div><i class="fa-solid fa-bars" onclick="toggleSidebar()"></i> Donor Dashboard</div>
            <div class="top-icons"><i class="fa-regular fa-bell"></i><i class="fa-regular fa-user"></i></div>
        </div>
        <div class="banner"><h3>Welcome back, Donor</h3><p class="muted">Your impact is feeding more communities every day.</p></div>
        <section class="grid">
            <div class="card"><div class="muted">Total Donations</div><div class="kpi">${totalDonations}</div></div>
            <div class="card"><div class="muted">Pending Donations</div><div class="kpi">${pendingDonations}</div></div>
            <div class="card"><div class="muted">NGOs Connected</div><div class="kpi">${ngoCount}</div></div>
            <div class="card"><div class="muted">Volunteers</div><div class="kpi">${volunteerCount}</div></div>
            <div class="card"><div class="muted">Food Saved</div><div class="kpi">${foodSavedToday}</div></div>
        </section>
        <section class="row">
            <div class="card">
                <div class="widget-title">Recent Donations</div>
                <table>
                    <tr><th>ID</th><th>Food</th><th>Quantity</th><th>Status</th><th>City</th></tr>
                    <c:forEach var="d" items="${recentDonations}">
                        <tr>
                            <td>${d.id}</td><td>${d.foodName}</td><td>${d.quantity}</td>
                            <td><span class="tag pending">${d.status}</span></td><td>${d.city}</td>
                        </tr>
                    </c:forEach>
                </table>
            </div>
            <div class="card">
                <div class="widget-title">Notifications</div>
                <c:forEach var="n" items="${notifications}">
                    <div class="notify">${n.message}</div>
                </c:forEach>
            </div>
        </section>
    </main>
</div>
<script src="https://cdn.jsdelivr.net/npm/sockjs-client@1/dist/sockjs.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/stompjs@2.3.3/lib/stomp.min.js"></script>
<script>
    const client = Stomp.over(new SockJS('/ws'));
    client.connect({}, function () {
        client.subscribe('/topic/notifications', function (m) {
            const box = document.querySelector('.card .notify');
            if (box) {
                const div = document.createElement('div');
                div.className = 'notify';
                div.textContent = m.body;
                box.parentNode.insertBefore(div, box.parentNode.firstChild.nextSibling);
            }
        });
        client.subscribe('/topic/donations', function () {
            window.location.reload();
        });
    });
</script>
</body>
</html>
