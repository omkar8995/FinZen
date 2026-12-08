<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Loans &amp; EMI Dashboard | FinZen Loan Finance</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/finzen.css"/>
</head>
<body>
<%@ include file="navbar.jspf" %>

<div class="grid-4" style="margin-bottom:1.5rem;">
    <div class="card">
        <div style="color:var(--muted); font-size:0.82rem;">BORROWER</div>
        <div style="font-size:1.15rem; font-weight:700;">${user.fullName}</div>
        <div style="color:var(--muted); font-size:0.85rem;">PAN: ${user.panNumber}</div>
    </div>
    <div class="card">
        <div style="color:var(--muted); font-size:0.82rem;">CIBIL SCORE</div>
        <div class="stat-value">${user.cibilScore}</div>
    </div>
    <div class="card">
        <div style="color:var(--muted); font-size:0.82rem;">MONTHLY INCOME</div>
        <div class="stat-value">₹${user.monthlyIncome}</div>
    </div>
    <div class="card">
        <div style="color:var(--muted); font-size:0.82rem;">INSTA EMI CARD LIMIT</div>
        <div class="stat-value">₹${user.emiCardLimit}</div>
    </div>
</div>

<div class="card">
    <h2 style="margin-bottom:0.6rem;">My Loan Applications</h2>
    <div style="overflow-x:auto;">
        <table>
            <thead>
                <tr>
                    <th>Ref #</th>
                    <th>Scheme</th>
                    <th>Principal</th>
                    <th>ROI</th>
                    <th>Tenure</th>
                    <th>Monthly EMI</th>
                    <th>Status</th>
                    <th>Remarks</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="app" items="${applications}">
                    <tr>
                        <td><strong>${app.applicationRef}</strong></td>
                        <td>${app.scheme.name}</td>
                        <td>₹${app.principalAmount}</td>
                        <td>${app.annualInterestRate}%</td>
                        <td>${app.tenureMonths}m</td>
                        <td><strong>₹${app.monthlyEmi}</strong></td>
                        <td><span class="pill status-${app.status}">${app.status}</span></td>
                        <td style="max-width:240px; font-size:0.82rem; color:var(--muted);">${app.adminRemarks}</td>
                        <td>
                            <c:if test="${app.status == 'DISBURSED' || app.status == 'CLOSED'}">
                                <a href="${pageContext.request.contextPath}/loan/${app.id}/schedule" class="btn btn-primary btn-sm">EMI Schedule</a>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

</div>
</body>
</html>
