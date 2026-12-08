<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Management | FinZen Loan Finance</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/finzen.css"/>
</head>
<body>
<%@ include file="navbar.jspf" %>

<c:if test="${not empty editUser}">
    <div class="card" style="margin-bottom:1.5rem; border-color: var(--primary);">
        <h2 style="margin-bottom:0.8rem;">Update User — ${editUser.fullName} (ID #${editUser.id})</h2>
        <form method="post" action="${pageContext.request.contextPath}/admin/users/${editUser.id}/update">
            <div style="display:grid; grid-template-columns:repeat(auto-fit, minmax(210px, 1fr)); gap:0.8rem;">
                <div class="form-group">
                    <label>Full Name</label>
                    <input type="text" name="fullName" value="${editUser.fullName}" required/>
                </div>
                <div class="form-group">
                    <label>Email</label>
                    <input type="email" name="email" value="${editUser.email}" required/>
                </div>
                <div class="form-group">
                    <label>Phone</label>
                    <input type="text" name="phone" value="${editUser.phone}" required/>
                </div>
                <div class="form-group">
                    <label>PAN Number</label>
                    <input type="text" name="panNumber" value="${editUser.panNumber}" required/>
                </div>
                <div class="form-group">
                    <label>Role</label>
                    <select name="role">
                        <option value="CUSTOMER" ${editUser.role == 'CUSTOMER' ? 'selected' : ''}>CUSTOMER</option>
                        <option value="ADMIN" ${editUser.role == 'ADMIN' ? 'selected' : ''}>ADMIN</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Monthly Income (₹)</label>
                    <input type="number" step="100" name="monthlyIncome" value="${editUser.monthlyIncome}" required/>
                </div>
                <div class="form-group">
                    <label>CIBIL Score (300–900)</label>
                    <input type="number" min="300" max="900" name="cibilScore" value="${editUser.cibilScore}" required/>
                </div>
                <div class="form-group">
                    <label>Insta EMI Card Limit (₹)</label>
                    <input type="number" step="500" name="emiCardLimit" value="${editUser.emiCardLimit}" required/>
                </div>
            </div>
            <div class="form-group" style="display:flex; align-items:center; gap:0.5rem;">
                <input type="checkbox" id="emiActive" name="instaEmiCardActive" value="true"
                       style="width:auto;" ${editUser.instaEmiCardActive ? 'checked' : ''}/>
                <label for="emiActive" style="margin:0;">Insta EMI Card Active</label>
            </div>
            <div style="display:flex; gap:0.6rem;">
                <button type="submit" class="btn btn-success">Save Changes</button>
                <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-outline">Cancel</a>
            </div>
        </form>
    </div>
</c:if>

<div class="card">
    <h2 style="margin-bottom:0.6rem;">All Registered Users</h2>
    <div style="overflow-x:auto;">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email / Phone</th>
                    <th>PAN</th>
                    <th>Role</th>
                    <th>Income</th>
                    <th>CIBIL</th>
                    <th>EMI Card</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="u" items="${users}">
                    <tr>
                        <td>#${u.id}</td>
                        <td><strong>${u.fullName}</strong></td>
                        <td>${u.email}<br/><span style="font-size:0.8rem; color:var(--muted);">${u.phone}</span></td>
                        <td>${u.panNumber}</td>
                        <td><span class="pill">${u.role}</span></td>
                        <td>₹${u.monthlyIncome}</td>
                        <td><strong>${u.cibilScore}</strong></td>
                        <td>
                            ${u.instaEmiCardActive ? 'Active' : 'Inactive'}<br/>
                            <span style="font-size:0.8rem; color:var(--muted);">₹${u.emiCardLimit}</span>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/admin/users/${u.id}/edit" class="btn btn-primary btn-sm">Edit</a>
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