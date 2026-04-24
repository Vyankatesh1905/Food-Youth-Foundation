<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<aside class="sidebar" id="sidebar">
    <div class="brand">Food <span>Youth</span> Foundation</div>
    <nav class="nav">
        <c:choose>
            <c:when test="${userRole == 'ADMIN'}">
                <a class="${currentPage == 'admin-dashboard' ? 'active' : ''}" href="/admin/dashboard">Admin Dashboard</a>
                <a class="${currentPage == 'manage-donations' ? 'active' : ''}" href="/admin/manage-donations">Manage Donations</a>
                <a class="${currentPage == 'manage-users' ? 'active' : ''}" href="/admin/manage-users">Manage Users</a>
                <a href="/admin/export/pdf">Export PDF</a>
                <a href="/logout">Logout</a>
            </c:when>
            <c:when test="${userRole == 'NGO'}">
                <a class="${currentPage == 'ngo-dashboard' ? 'active' : ''}" href="/ngo/dashboard">NGO Dashboard</a>
                <a href="/ngo/dashboard">Available Donations</a>
                <a href="/ngo/dashboard">Accepted Pickups</a>
                <a href="/logout">Logout</a>
            </c:when>
            <c:when test="${userRole == 'VOLUNTEER'}">
                <a class="${currentPage == 'volunteer-dashboard' ? 'active' : ''}" href="/volunteer/dashboard">Volunteer Dashboard</a>
                <a href="/volunteer/dashboard">Assigned Pickups</a>
                <a href="/volunteer/dashboard">Delivery Status</a>
                <a href="/logout">Logout</a>
            </c:when>
            <c:otherwise>
                <a class="${currentPage == 'dashboard' ? 'active' : ''}" href="/dashboard">Dashboard</a>
                <a class="${currentPage == 'donate' ? 'active' : ''}" href="/donate">Donate Food</a>
                <a class="${currentPage == 'analytics' ? 'active' : ''}" href="/analytics">Analytics</a>
                <a href="/logout">Logout</a>
            </c:otherwise>
        </c:choose>
    </nav>
</aside>
