<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Food Youth Foundation</title>
    <link rel="stylesheet" href="/assets/css/app.css"/>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css"/>
</head>
<body>
<div class="layout" style="display:grid;place-items:center;">
    <div class="panel" style="width:min(420px,92vw);margin-top:40px;">
        <h2>Welcome Back</h2>
        <p class="muted">Sign in to your Food Youth Foundation dashboard</p>
        <c:if test="${not empty successMessage}">
            <div class="notify">${successMessage}</div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="notify">${errorMessage}</div>
        </c:if>
        <form method="post" action="/auth/login">
            <input type="email" name="email" placeholder="Email" required/><br/><br/>
            <input type="password" name="password" placeholder="Password" required/><br/><br/>
            <button class="btn" type="submit" style="width:100%;">Login</button>
        </form>
        <p class="muted" style="margin-top:12px;">New here? <a href="/auth/register" style="color:#d90429;">Create account</a></p>
        <p class="muted"><a href="/auth/forgot-password" style="color:#d90429;">Forgot Password</a></p>
    </div>
</div>
</body>
</html>
