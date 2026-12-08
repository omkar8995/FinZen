<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Loan Underwriting Desk | FinZen Loan Finance</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/finzen.css"/>
</head>
<body>
<%@ include file="navbar.jspf" %>

<div class="grid-4" style="margin-bottom:1.5rem;">
    <div class="card">
        <div style="color:var(--muted); font-size:0.82rem;">TOTAL APPLICATIONS</div>
        <div class="stat-value">${metrics.totalApplications}</div>
    </div>
    <div class="card">
        <div style="color:var(--muted); font-size:0.82rem;">PENDING REVIEW</div>
        <div class="stat-value" style="color:var(--warn);">${metrics.pendingCount}</div>
    </div>
    <div class="card">
        <div style="color:var(--muted); font-size:0.82rem;">DISBURSED LOANS</div>
        <div class="stat-value" style="color:var(--accent);">${metrics.disbursedCount}</div>
    </div>
    <div class="card">
        <div style="color:var(--muted); font-size:0.82rem;">TOTAL DISBURSED VOLUME</div>
        <div class="stat-value">₹${metrics.totalDisbursedAmount}</div>
    </div>
</div>

<div class="card">
    <h2 style="margin-bottom:0.6rem;">Loan Sanction &amp; Disbursal Queue</h2>
    <div style="overflow-x:auto;">
        <table>
            <thead>
                <tr>
                    <th>Ref</th>
                    <th>Applicant</th>
                    <th>Scheme</th>
                    <th>Amount</th>
                    <th>EMI</th>
                    <th>Income / CIBIL</th>
                    <th>Status</th>
                    <th>Decision</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="app" items="${applications}">
                    <tr>
                        <td><strong>${app.applicationRef}</strong></td>
                        <td>${app.applicant.fullName}<br/><span style="font-size:0.78rem; color:var(--muted);">${app.applicant.panNumber}</span></td>
                        <td>${app.scheme.name}</td>
                        <td>₹${app.principalAmount} (${app.tenureMonths}m)</td>
                        <td>₹${app.monthlyEmi}</td>
                        <td>₹${app.applicantMonthlyIncome} / <strong>${app.applicantCibilScore}</strong></td>
                        <td><span class="pill status-${app.status}">${app.status}</span></td>
                        <td>
                            <c:if test="${app.status == 'PENDING_REVIEW'}">
                                <form method="post" action="${pageContext.request.contextPath}/admin/loans/${app.id}/decision" style="display:flex; gap:0.35rem; flex-wrap:wrap;">
                                    <input type="text" name="remarks" placeholder="Remarks" style="width:120px; padding:0.35rem 0.5rem; font-size:0.8rem;"/>
                                    <button type="submit" name="decision" value="APPROVE" class="btn btn-success btn-sm">Approve &amp; Disburse</button>
                                    <button type="submit" name="decision" value="REJECT" class="btn btn-danger btn-sm">Reject</button>
                                </form>
                            </c:if>
                            <c:if test="${app.status != 'PENDING_REVIEW'}">
                                <span style="font-size:0.82rem; color:var(--muted);">${app.adminRemarks}</span>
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
