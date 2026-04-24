<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Forgot Password - Food Youth Foundation</title>
    <link rel="stylesheet" href="/assets/css/app.css"/>
</head>
<body>
<div class="layout" style="display:grid;place-items:center;">
    <div class="panel" style="width:min(420px,92vw);margin-top:40px;">
        <h2>Forgot Password</h2>
        <p class="muted">Enter your registered email to receive reset instructions.</p>
        <form method="get" action="/auth/login">
            <input type="email" placeholder="Registered Email" required/><br/><br/>
            <button class="btn" type="submit" style="width:100%;">Send Reset Link</button>
        </form>
    </div>
</div>
</body>
</html>
