<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<jsp:include page="/WEB-INF/jsp/header.jsp">
    <jsp:param name="pageTitle" value="Dnevnik rada"/>
    <jsp:param name="active" value="diary"/>
</jsp:include>


<div class="page-header">
    <div>
        <h1 class="page-title">Praćenje rada studenata</h1>
        <p class="page-subtitle">Dnevnik rada, povratne informacije i ocjenjivanje</p>
    </div>
</div>

<%-- Alerts --%>
<c:if test="${not empty successMsg}">
    <div class="alert alert-success">✓ ${successMsg}</div>
</c:if>
<c:if test="${not empty errorMsg}">
    <div class="alert alert-error">✗ ${errorMsg}</div>
</c:if>

<c:if test="${not empty param.success}">
	<div class="alert alert-success">✓ ${param.success}</div>
</c:if>
<c:if test="${not empty param.error}">
    <div class="alert alert-error">✗ ${param.error}</div>
</c:if>


<%-- student select --%>
<div class="card">
	<div class="card-title">Odaberi studenta</div>
	<form method="get" action="${pageContext.request.contextPath}/diary" class="search-bar">
		<select name="studentId" style="max-width:320px;">
            <option value="">— Odaberi studenta —</option>
            <c:forEach var="s" items="${students}">
                <option value="${s.id}"
                    ${selectedStudent != null and selectedStudent.id eq s.id ? 'selected' : ''}>
                    ${s.firstName} ${s.lastName} - (${s.username})
                </option>
            </c:forEach>
        </select>
        <button type="submit" class="btn btn-primary">Prikazi</button>
        <c:if test="${not empty selectedStudent}">
            <a href="${pageContext.request.contextPath}/diary" class="btn btn-secondary">Poništi</a>
        </c:if>
	</form>
</div>



<%-- diary and grading --%>
<c:if test="${not empty selectedStudent}">
<div style="display:grid;grid-template-columns:1fr 340px;gap:1.5rem;align-items:start;">
	
	<%--diary entries --%>
	<div class="card" style="margin-bottom:0;">
		<div class="card-title">
			Dnevnik rada — ${selectedStudent.firstName} ${selectedStudent.lastName}
		</div>
		
		<c:choose>
			<c:when test="${empty diary}">
				<div class="empty-state">
					<div class="empty-icon">📖</div>
					<p>Student još nije unio zapise u dnevnik rada</p>
				</div>
			</c:when>
			<c:otherwise>
				<c:forEach var="d" items="${diary}">
					<div class="week-card">
							<div class="week-label">
								Sedmica ${d.week}
                            	<c:if test="${not empty d.internshipName}">
                                	— <span style="font-weight:500;color:var(--gray-600);">${d.internshipName}</span>
                            	</c:if>
							</div>
							<div class="week-dates">${d.dateFrom} – ${d.dateTo}</div>
                        	<div class="week-activities">${d.activities}</div>
					</div>
				</c:forEach>
			</c:otherwise>
		</c:choose>
	</div>
	
	<%--grading sidebar --%>
	<div>
		<div class="card" style="margin-bottom:0;">
			<div class="card-title">
				Ocijeni studenta
			</div>
		
			<c:choose>
				<c:when test="${empty applications}">
					<p style="color:var(--gray-400);font-size:0.88rem;">
                        Student nema prihvaćenih prijava za ocjenjivanje.
                    </p>
				</c:when>
				<c:otherwise>
					<form method="post" action="${pageContext.request.contextPath}/diary" id="formGrade" onsubmit="return validateRequired('formGrade')">
						<input type="hidden" name="action" value="grade">
						<input type="hidden" name="studentId" value="${selectedStudent.id}">
						
						
						<div class="form-group">
							<label>Prijava (praksa) *</label>
							<select name="internshipId" required>
								<option value="">— Odaberi praksu —</option>
                                <c:forEach var="app" items="${applications}">
                                    <c:if test="${app['status'] eq 'ACCEPTED'}">
                                        <option value="${app['internshipId']}">${app['internshipName']}</option>
                                    </c:if>
                                </c:forEach>
							</select>
							<span class="field-error" data-err="applicationId"></span>
						</div>
							
						<div class="form-group">
							<label>Ocjena (1 - 10) *</label>
							<select name="grade" required>
								<option value="">— Ocjena —</option>
                                <option value="10">10 — Izvanredan</option>
                                <option value="9">9 — Odličan</option>
                                <option value="8">8 — Vrlo dobar</option>
                                <option value="7">7 — Dobar</option>
                                <option value="6">6 — Dovoljan</option>
                                <option value="5">5 — Nedovoljan</option>
							</select>
						</div>
						
						<div class="form-group">
							<label>Komentar / povratna informacija</label>
							<textarea name="feedback" rows="4" placeholder="Unesite komentar..."></textarea>
						</div>
						
						<div class="form-action">
							<button type="submit" class="btn btn-primary" style="width:100%;">Sačuvaj ocjenu</button>
						</div>
						
						
					</form>
				</c:otherwise>
			</c:choose>
		</div>
		
		
		
		<%-- link to full student detail --%>
		<div style="margin-top:0.75rem;">
			<a href="${pageContext.request.contextPath}/studentDetail?id=${selectedStudent.id}" class="btn btn-outline" style="width:100%;justify-content:center;">
				Pogledaj detalje studenta
			</a>
		</div>
		
	
	
	</div>
	
	
	
	
	
	
</div>
</c:if>



<style>
@media (max-width: 768px) {
    div[style*="grid-template-columns:1fr 340px"] {
        grid-template-columns: 1fr !important;
    }
}
</style>

<jsp:include page="/WEB-INF/jsp/footer.jsp"/>