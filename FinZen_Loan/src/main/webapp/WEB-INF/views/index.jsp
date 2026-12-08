<%@ page contentType="text/html;charset=UTF-8" language="java" %>
	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<!DOCTYPE html>
		<html>

		<head>
			<title>FinZen Loan Finance | Instant Loans & EMI Platform</title>
			<link rel="stylesheet" href="${pageContext.request.contextPath}/css/finzen.css" />
		</head>

		<body>
			<%@ include file="navbar.jspf" %>

				<section class="hero">
					<div>
						<span class="pill">BAJAJ FINANCE STYLE DIGITAL LENDING</span>
						<h1>Instant Loans, No-Cost EMI &amp; Smart Repayment</h1>
						<p>Check eligibility in seconds, calculate monthly EMIs transparently, apply digitally, and
							track every installment from a unified MVC portal.</p>
						<div style="display:flex; gap:0.75rem; flex-wrap:wrap;">
							<a href="${pageContext.request.contextPath}/apply" class="btn btn-primary">Apply for
								Loan</a>
							<a href="${pageContext.request.contextPath}/eligibility" class="btn btn-outline">Check
								Credit Eligibility</a>
						</div>
					</div>

					<div class="card">
						<h3 style="margin-bottom:0.8rem;">Quick EMI Calculator</h3>
						<form method="get" action="${pageContext.request.contextPath}/">
							<div class="form-group">
								<label>Loan Amount (₹)</label>
								<input type="number" name="calcAmount" value="${calcAmount}" min="10000" step="5000"
									required />
							</div>
							<div style="display:grid; grid-template-columns:1fr 1fr; gap:0.7rem;">
								<div class="form-group">
									<label>Interest Rate (% p.a.)</label>
									<input type="number" name="calcRate" value="${calcRate}" min="0" max="36"
										step="0.05" required />
								</div>
								<div class="form-group">
									<label>Tenure (Months)</label>
									<input type="number" name="calcTenure" value="${calcTenure}" min="3" max="240"
										required />
								</div>
							</div>
							<button type="submit" class="btn btn-primary" style="width:100%;">Calculate EMI</button>
						</form>
						<div style="margin-top:1rem; padding-top:0.85rem; border-top:1px solid var(--border);">
							<div>Monthly EMI: <strong
									style="color:var(--primary); font-size:1.25rem;">₹${emiPreview.monthlyEmi}</strong>
							</div>
							<div style="color:var(--muted); font-size:0.85rem;">
								Total Interest: ₹${emiPreview.totalInterest} | Total Payable:
								₹${emiPreview.totalPayable}
							</div>
						</div>
					</div>
				</section>

				<div
					style="display:flex; justify-content:space-between; align-items:center; flex-wrap:wrap; gap:0.75rem;">
					<h2 class="section-title" style="margin:0;">Loan &amp; Insta EMI Schemes</h2>
					<div style="display:flex; gap:0.45rem; flex-wrap:wrap;">
						<a class="btn btn-outline btn-sm"href="${pageContext.request.contextPath}/?category=ALL">All</a>
						<a class="btn btn-outline btn-sm"href="${pageContext.request.contextPath}/?category=PERSONAL">Personal</a>
						<a class="btn btn-outline btn-sm"href="${pageContext.request.contextPath}/?category=HOME">Home</a>
						<a class="btn btn-outline btn-sm"href="${pageContext.request.contextPath}/?category=BUSINESS">Business</a>
						<a class="btn btn-outline btn-sm"href="${pageContext.request.contextPath}/?category=VEHICLE">Vehicle</a>
						<a class="btn btn-outline btn-sm"href="${pageContext.request.contextPath}/?category=EMI_CARD">EMI Card</a>
						<a class="btn btn-outline btn-sm"href="${pageContext.request.contextPath}/?category=EDUCATION">Education</a>
						<a class="btn btn-outline btn-sm"href="${pageContext.request.contextPath}/?category=GOLD">Gold</a>
						<a class="btn btn-outline btn-sm"href="${pageContext.request.contextPath}/?category=MEDICAL">Medical</a>
						<a class="btn btn-outline btn-sm"href="${pageContext.request.contextPath}/?category=PROPERTY">Property</a>
					</div>
				</div>

				<div class="grid-3" style="margin-top:1.1rem;">
					<c:forEach var="s" items="${schemes}">
						<div class="card">
							<span class="pill">${s.highlightBadge}</span>
							<h3>${s.name}</h3>
							<p style="color:var(--muted); font-size:0.9rem; margin:0.45rem 0 0.85rem;">${s.description}
							</p>
							<div style="font-size:0.88rem; margin-bottom:1rem;">
								<div><strong>ROI:</strong> ${s.annualInterestRate}% p.a. | <strong>Min CIBIL:</strong>
									${s.minCibilRequired}</div>
								<div><strong>Amount:</strong> ₹${s.minAmount} – ₹${s.maxAmount}</div>
								<div><strong>Tenure:</strong> ${s.minTenureMonths} – ${s.maxTenureMonths} months</div>
							</div>
							<a href="${pageContext.request.contextPath}/apply?schemeId=${s.id}"
								class="btn btn-primary btn-sm">Apply Now</a>
						</div>
					</c:forEach>
				</div>

				</div>
		</body>

		</html>