<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Create Account | FinZen Loan Finance</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/finzen.css"/>
</head>
<body>
<%@ include file="navbar.jspf" %>

<div class="card" style="max-width:540px; margin:1.5rem auto;">
    <h2 style="margin-bottom:0.8rem;">Customer Onboarding &amp; Credit Profile</h2>
    <form method="post" action="${pageContext.request.contextPath}/register">
        <div class="form-group">
            <label>Full Name</label>
            <input type="text" name="fullName" required/>
        </div>
        <div style="display:grid; grid-template-columns:1fr 1fr; gap:0.75rem;">
            <div class="form-group">
                <label>Email</label>
                <input type="email" name="email" required/>
            </div>
            <div class="form-group">
                <label>Mobile Number</label>
                <input type="text" name="phone" required/>
            </div>
        </div>
        <div style="display:grid; grid-template-columns:1fr 1fr; gap:0.75rem;">
            <div class="form-group">
                <label>PAN Number</label>
                <input type="text" name="panNumber" placeholder="ABCDE1234F" required/>
            </div>
            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password" minlength="4" required/>
            </div>
        </div>
        <div style="display:grid; grid-template-columns:1fr 1fr; gap:0.75rem;">
            <div class="form-group">
                <label>Monthly Income (₹)</label>
                <input type="number" name="monthlyIncome" value="55000" min="10000" required/>
            </div>
            <div class="form-group">
                <label>CIBIL Score (300–900)</label>
                <input type="number" name="cibilScore" value="760" min="300" max="900" required/>
            </div>
        </div>
        <button type="submit" class="btn btn-primary" style="width:100%;">Register &amp; Activate Profile</button>
    </form>
</div>

</div>
</body>
</html>
