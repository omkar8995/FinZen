<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Apply for Loan | FinZen Loan Finance</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/finzen.css"/>
</head>
<body>
<%@ include file="navbar.jspf" %>

<div class="card" style="max-width:680px; margin:0 auto;">
    <h2 style="margin-bottom:0.4rem;">Digital Loan Application</h2>
    <p style="color:var(--muted); font-size:0.9rem; margin-bottom:1.2rem;">
        EMI, total interest, processing fee, and net disbursal are automatically computed on submission.
    </p>

    <form method="post" action="${pageContext.request.contextPath}/apply">
        <div class="form-group">
            <label>Select Loan Scheme</label>
            <select name="schemeId" required>
                <c:forEach var="s" items="${schemes}">
                    <option value="${s.id}" ${s.id == selectedSchemeId ? 'selected' : ''}>
                        ${s.name} (${s.annualInterestRate}% p.a. | ₹${s.minAmount} - ₹${s.maxAmount})
                    </option>
                </c:forEach>
            </select>
        </div>

        <div style="display:grid; grid-template-columns:1fr 1fr; gap:0.8rem;">
            <div class="form-group">
                <label>Loan Principal Amount (₹)</label>
                <input type="number" name="principalAmount" value="250000" min="10000" step="5000" required/>
            </div>
            <div class="form-group">
                <label>Tenure (Months)</label>
                <input type="number" name="tenureMonths" value="24" min="3" max="240" required/>
            </div>
        </div>

        <div style="display:grid; grid-template-columns:1fr 1fr 1fr; gap:0.8rem;">
            <div class="form-group">
                <label>Employment Type</label>
                <select name="employmentType">
                    <option value="SALARIED">Salaried</option>
                    <option value="SELF_EMPLOYED">Self-Employed / Business</option>
                </select>
            </div>
            <div class="form-group">
                <label>Monthly Income (₹)</label>
                <input type="number" name="monthlyIncome" value="${user.monthlyIncome}" min="5000" required/>
            </div>
            <div class="form-group">
                <label>CIBIL Score</label>
                <input type="number" name="cibilScore" value="${user.cibilScore}" min="300" max="900" required/>
            </div>
        </div>

        <div class="form-group">
            <label>Loan Purpose</label>
            <input type="text" name="loanPurpose" placeholder="e.g., Home renovation, Medical, Business stock, Vehicle purchase" required/>
        </div>

        <button type="submit" class="btn btn-primary" style="width:100%;">Submit Loan Application</button>
    </form>
</div>

</div>
</body>
</html>
