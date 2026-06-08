<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<jsp:include page="/WEB-INF/jsp/header.jsp">
    <jsp:param name="pageTitle" value="Detalji studenta"/>
    <jsp:param name="active" value="students"/>
</jsp:include>

<div class="page-header">
    <div>
        <h1 class="page-title">
			<c:choose>
				<c:when test="${not empty student}">${student.firstName} ${student.lastName}</c:when>
                <c:otherwise>Detalji studenta</c:otherwise>
			</c:choose>
		</h1>
        <c:if test="${not empty student}">
            <p class="page-subtitle">${student.username}</p>
        </c:if>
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

<c:if test="${empty student}">
    <div class="card"><p style="color:var(--gray-400);">Student nije pronađen.</p></div>
</c:if>


<%-- student info --%>
<c:if test="${not empty student}">
<div class="card">
	<div class="card-title">Osnovni podaci</div>
	<div class="info-grid">
		<div class="info-item">
			<label>Ime</label>
			<span>${student.firstName}</span>
		</div>
		<div class="info-item">
			<label>Prezime</label>
			<span>${student.lastName}</span>
		</div>
		<div class="info-item">
			<label>Datum rođenja</label>
			<span>${not empty student.birthDate ? student.birthDate : '—'}</span>
		</div>
		<div class="info-item">
			<label>Email</label>
			<span>${student.email}</span>
		</div>
		<div class="info-item">
			<label>Telefon</label>
			<span>${not empty student.phone ? student.phone : '—'}</span>
		</div>
		<div class="info-item">
			<label>Adresa</label>
			<span>${not empty student.address ? student.address : '—'}</span>
		</div>
	</div>
</div>


<%-- cv --%>
<div class="card">
    <div class="card-title">CV — Europass</div>
    <c:choose>
        <c:when test="${empty cv}">
            <p style="color:var(--gray-400);font-size:0.9rem;">Student još nije kreirao CV.</p>
        </c:when>
        <c:otherwise>
            <c:if test="${not empty cv.summary}">
                <div class="cv-section">
                    <div class="cv-section-title">Kratki opis</div>
                    <p style="font-size:0.9rem;color:var(--gray-700);">${cv.summary}</p>
                </div>
            </c:if>
            <c:if test="${not empty cv.education}">
                <div class="cv-section">
                    <div class="cv-section-title">Obrazovanje</div>
                    <c:forEach var="edu" items="${cv.education}">
                        <div class="cv-entry">
                            <div class="cv-entry-title">${edu.institution} — ${edu.degree}</div>
                            <div class="cv-entry-sub">${edu.major} · ${edu.startYear} – ${edu.endYear}</div>
                            <c:if test="${not empty edu.description}">
                                <p style="font-size:0.82rem;color:var(--gray-600);margin-top:0.25rem;">${edu.description}</p>
                            </c:if>
                        </div>
                    </c:forEach>
                </div>
            </c:if>
            <c:if test="${not empty cv.experience}">
                <div class="cv-section">
                    <div class="cv-section-title">Radno iskustvo</div>
                    <c:forEach var="exp" items="${cv.experience}">
                        <div class="cv-entry">
                            <div class="cv-entry-title">${exp.position} @ ${exp.company}</div>
                            <div class="cv-entry-sub">${exp.dateFrom} – ${not empty exp.dateTo ? exp.dateTo : 'sada'}</div>
                            <c:if test="${not empty exp.description}">
                                <p style="font-size:0.82rem;color:var(--gray-600);margin-top:0.25rem;">${exp.description}</p>
                            </c:if>
                        </div>
                    </c:forEach>
                </div>
            </c:if>
            <c:if test="${not empty cv.internships}">
                <div class="cv-section">
                    <div class="cv-section-title">Prethodne prakse</div>
                    <c:forEach var="intern" items="${cv.internships}">
                        <div class="cv-entry">
                            <div class="cv-entry-title">${intern.company}</div>
                            <div class="cv-entry-sub">${intern.dateFrom} – ${not empty intern.dateTo ? intern.dateTo : 'sada'}</div>
                        </div>
                    </c:forEach>
                </div>
            </c:if>
            <c:if test="${not empty cv.skills}">
                <div class="cv-section">
                    <div class="cv-section-title">Vještine</div>
                    <div>
                        <c:forEach var="sk" items="${cv.skills}">
                            <span class="tag">${sk.name} <c:if test="${not empty sk.level}">· ${sk.level}</c:if></span>
                        </c:forEach>
                    </div>
                </div>
            </c:if>
            <c:if test="${not empty cv.interests}">
                <div class="cv-section">
                    <div class="cv-section-title">Interesovanja</div>
                    <div>
                        <c:forEach var="i" items="${cv.interests}">
                            <span class="tag" style="background:var(--gray-100);color:var(--gray-700);">${i.name}</span>
                        </c:forEach>
                    </div>
                </div>
            </c:if>
        </c:otherwise>
    </c:choose>
</div>

<%-- applications --%>
<div class="card">
    <div class="card-title">Prijave na prakse</div>
    <c:choose>
        <c:when test="${empty applications}">
            <p style="color:var(--gray-400);font-size:0.9rem;">Student se nije prijavio ni na jednu praksu.</p>
        </c:when>
        <c:otherwise>
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>Praksa</th>
                            <th>Status</th>
                            <th>Datum prijave</th>
                            <th>Ocijeni</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="app" items="${applications}">
                            <tr>
                                <td>${app.internshipName}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${app.status eq 'ACCEPTED'}"><span class="badge badge-success">Prihvaćen</span></c:when>
                                        <c:when test="${app.status eq 'REJECTED'}"><span class="badge badge-error">Odbijen</span></c:when>
                                        <c:otherwise><span class="badge badge-warning">Na čekanju</span></c:otherwise>
                                    </c:choose>
                                </td>
                                <td>${app.appliedAt}</td>
                                <td>
                                    <c:if test="${app.status eq 'ACCEPTED'}">
                                        <button class="btn btn-secondary btn-sm"
                                                onclick="openGradeModal(${app.id}, '${app.internshipName}')">
                                            Ocijeni
                                        </button>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:otherwise>
    </c:choose>
</div>


<%-- work diary --%>
<div class="card">
    <div class="card-title">Dnevnik rada</div>
    <c:choose>
        <c:when test="${empty diary}">
            <p style="color:var(--gray-400);font-size:0.9rem;">Student još nije unio ništa u dnevnik rada.</p>
        </c:when>
        <c:otherwise>
            <c:forEach var="d" items="${diary}">
                <div class="week-card">
                    <div class="week-label">Sedmica ${d.week} — ${d.internshipName}</div>
                    <div class="week-dates">${d.dateFrom} – ${d.dateTo}</div>
                    <div class="week-activities">${d.activities}</div>
                </div>
            </c:forEach>
        </c:otherwise>
    </c:choose>
</div>
</c:if>

<%-- grading modal --%>
<div class="modal-overlay" id="modalGrade">
	<div class="modal">
		<div class="modal-header">
			<span class="modal-title">Ocijeni studenta</span>
		</div>
		
		<p id="gradeInternshipName" style="font-size:0.85rem;color:var(--gray-500);margin-bottom:1rem;"></p>
		
		<form method="post" action="${pageContext.request.contextPath}/studentDetail" id="formGrade" onsubmit="return validateRequired('formGrade')">
            <input type="hidden" name="action" value="grade">
            <input type="hidden" name="studentId" value="${student.id}">
            <input type="hidden" name="applicationId" id="gradeAppId">
            <div class="form-group">
                <label>Ocjena (1–10) *</label>
                <select name="grade" required>
                    <option value="">— Odaberi ocjenu —</option>
                    <option value="10">10 — Izvanredan</option>
                    <option value="9">9 — Odličan</option>
                    <option value="8">8 — Vrlo dobar</option>
                    <option value="7">7 — Dobar</option>
                    <option value="6">6 — Dovoljan</option>
                    <option value="5">5 — Nedovoljan</option>
                </select>
                <span class="field-error" data-err="grade"></span>
            </div>
            <div class="form-group">
                <label>Komentar / povratna informacija</label>
                <textarea name="feedback" rows="4" placeholder="Unesite komentar..."></textarea>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Sačuvaj ocjenu</button>
                <button type="button" class="btn btn-secondary" onclick="closeModal('modalGrade')">Odustani</button>
            </div>
        </form>
	</div>
</div>


<script>
function openGradeModal(appId, internshipName) {
    document.getElementById('gradeAppId').value = appId;
    document.getElementById('gradeInternshipName').textContent = 'Praksa: ' + internshipName;
    openModal('modalGrade');
}
</script>



<jsp:include page="/WEB-INF/jsp/footer.jsp"/>

