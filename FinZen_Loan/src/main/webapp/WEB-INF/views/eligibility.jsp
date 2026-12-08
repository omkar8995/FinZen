<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Loan Eligibility &amp; FOIR Check | FinZen Loan Finance</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/finzen.css"/>
</head>
<body>
<%@ include file="navbar.jspf" %>

<div class="hero">
    <div class="card">
        <h2 style="margin-bottom:0.8rem;">Instant Eligibility &amp; Credit Check</h2>
        <form method="post" action="${pageContext.request.contextPath}/eligibility/check">
            <div class="form-group">
                <label>Monthly Net Income (₹)</label>
                <input type="number" name="monthlyIncome" value="${income}" min="5000" step="1000" required/>
            </div>
            <div class="form-group">
                <label>CIBIL / Credit Score (300–900)</label>
                <input type="number" name="cibilScore" value="${cibil}" min="300" max="900" required/>
            </div>
            <div class="form-group">
                <label>Desired Loan Amount (₹)</label>
                <input type="number" name="requestedAmount" value="${amount}" min="10000" step="10000" required/>
            </div>
            <button type="submit" class="btn btn-primary" style="width:100%;">Evaluate Eligibility</button>
        </form>
    </div>

    <div class="card">
        <span class="pill">${eligibility.riskBand}</span>
        <h3 style="margin-bottom:0.6rem;">Assessment Summary</h3>
        <p><strong>Eligibility Status:</strong> ${eligibility.eligible ? "Eligible for Loan Processing" : "Needs Income / Credit Improvement"}</p>
        <p><strong>Max Affordable Monthly EMI (50% FOIR):</strong> ₹${eligibility.maxAffordableEmi}</p>
        <p><strong>Estimated Pre-Qualified Loan Limit:</strong> ₹${eligibility.estimatedMaxLoan}</p>
        <p><strong>Requested Amount Within Capacity:</strong> ${eligibility.withinCapacity ? "Yes" : "Exceeds Recommended Limit"}</p>
        <div style="margin-top:1rem;">
            <a href="${pageContext.request.contextPath}/apply" class="btn btn-success">Proceed to Loan Application</a>
        </div>
    </div>
</div>

</div>
</body>
</html>
