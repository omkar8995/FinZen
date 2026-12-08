<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sign In | FinZen Loan Finance</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/finzen.css"/>
</head>
<body>
<%@ include file="navbar.jspf" %>

<div class="card" style="max-width:440px; margin:2rem auto;">
    <h2 style="margin-bottom:0.4rem;">Sign In</h2>
  
    <form method="post" action="${pageContext.request.contextPath}/login">
        <div class="form-group">
            <label>Email Address</label>
            <input type="email" name="email" required/>
        </div>
        <div class="form-group">
            <label>Password</label>
            <input type="password" name="password" required/>
        </div>
        <button type="submit" class="btn btn-primary" style="width:100%;">Login</button>
    </form>
</div>

</div>
</body>
</html>
