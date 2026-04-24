<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register - Food Youth Foundation</title>
    <link rel="stylesheet" href="/assets/css/app.css"/>
</head>
<body>
<div class="layout" style="display:grid;place-items:center;">
    <div class="panel" style="width:min(560px,92vw);margin-top:24px;">
        <h2>Create Account</h2>
        <form method="post" action="/auth/register" class="form-grid">
            <input name="fullName" placeholder="Full Name" required/>
            <input name="email" type="email" placeholder="Email" required/>
            <input name="phone" placeholder="Phone Number" required/>
            <input name="city" placeholder="City" required/>
            <select name="role">
                <option value="DONOR">Donor</option>
                <option value="NGO">NGO</option>
                <option value="VOLUNTEER">Volunteer</option>
                <option value="ADMIN">Admin</option>
            </select>
            <input name="password" type="password" placeholder="Password" required/>
            <input type="password" placeholder="Confirm Password" required/>
            <button class="btn" type="submit">Register</button>
            <a class="btn ghost" href="/auth/login" style="display:inline-flex;align-items:center;justify-content:center;">Back to Login</a>
        </form>
    </div>
</div>
</body>
</html>
