<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>EMI Repayment Schedule | FinZen Loan Finance</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/finzen.css"/>
</head>
<body>
<%@ include file="navbar.jspf" %>

<div class="card" style="margin-bottom:1.2rem;">
    <h2>Repayment Schedule — ${loan.applicationRef} (${loan.scheme.name})</h2>
    <p style="color:var(--muted);">
        Principal: ₹${loan.principalAmount} | EMI: ₹${loan.monthlyEmi}/mo | Total Payable: ₹${loan.totalPayable} | Status: <strong>${loan.status}</strong>
    </p>
</div>

<div class="card">
    <div style="overflow-x:auto;">
        <table>
            <thead>
                <tr>
                    <th>#</th>
                    <th>Due Date</th>
                    <th>EMI (₹)</th>
                    <th>Principal (₹)</th>
                    <th>Interest (₹)</th>
                    <th>Balance (₹)</th>
                    <th>Status</th>
                    <th>Pay</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="inst" items="${schedule}">
                    <tr>
                        <td>${inst.installmentNumber}</td>
                        <td>${inst.dueDate}</td>
                        <td><strong>₹${inst.emiAmount}</strong></td>
                        <td>₹${inst.principalComponent}</td>
                        <td>₹${inst.interestComponent}</td>
                        <td>₹${inst.remainingBalance}</td>
                        <td><span class="pill status-${inst.paymentStatus}">${inst.paymentStatus}</span></td>
                        <td>
                            <c:if test="${inst.paymentStatus != 'PAID'}">
                                <form method="post" action="${pageContext.request.contextPath}/installment/${inst.id}/pay" style="display:inline;">
                                    <input type="hidden" name="loanId" value="${loan.id}"/>
                                    <button type="submit" class="btn btn-success btn-sm">Pay EMI</button>
                                </form>
                            </c:if>
                            <c:if test="${inst.paymentStatus == 'PAID'}">
                                <span style="font-size:0.8rem; color:var(--muted);">${inst.transactionRef}</span>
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
