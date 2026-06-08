<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<jsp:include page="/WEB-INF/jsp/header.jsp">
    <jsp:param name="pageTitle" value="Prakse"/>
    <jsp:param name="active" value="internships"/>
</jsp:include>

<div class="page-header">
    <div>
        <h1 class="page-title">Oglasi za prakse</h1>
        <p class="page-subtitle">Ukupno: ${total} prakse</p>
    </div>
</div>

<%-- Alerts --%>
<c:if test="${not empty errorMsg}">
    <div class="alert alert-error">✗ ${errorMsg}</div>
</c:if>




<div class="card">
	<form method="get" action="${pageContext.request.contextPath}/internships" class="search-bar">
		<input type="text" name="search" placeholder="Pretrazi po nazivu, kompaniji ili tehnologiji..." value="${search}" id="searchInput" style="max-width:360px;">
		<button type="submit" class="btn btn-secondary">Pretrazi</button>
		<c:if test="${not empty search}">
            <a href="${pageContext.request.contextPath}/internships" class="btn btn-secondary">Poništi</a>
        </c:if>
	</form>
	
	<div class="table-wrapper" style="margin-top:1.25rem;">
		<table>
			<thead>
				<tr>
					<th>#</th>
					<th>Naziv</th>
					<th>Kompanija</th>
					<th>Tehnologije</th>
					<th>Period</th>
					<th>Mjesta</th>
					<th>Status</th>
					<th>Prijave</th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${empty internships}">
						<tr>
							<td colspan="8" style="text-align:center;color:var(--gray-400);padding:2rem;">
								Nema oglasa za prikaz.
							</td>
						</tr>
					</c:when>
					<c:otherwise>
						<c:forEach var="i" items="${internships}">
							<tr>
								<td>${i.id}</td>
								<td><strong>${i.name}</strong></td>
								<td>${i.companyName}</td>
								<td>
									<c:if test="${not empty i.technology}">
                                        <c:forEach var="tech" items="${i.technology.split(',')}" varStatus="st">
                                            <span class="tag">${tech.trim()}</span>
                                        </c:forEach>
                                    </c:if>
                                    <c:if test="${empty i.technology}">—</c:if>
								</td>
								<td style="white-space:nowrap;">
                                    <c:if test="${not empty i.periodFrom}">${i.periodFrom}</c:if>
                                    <c:if test="${not empty i.periodFrom and not empty i.periodTo}"> – </c:if>
                                    <c:if test="${not empty i.periodTo}">${i.periodTo}</c:if>
                                    <c:if test="${empty i.periodFrom and empty i.periodTo}">—</c:if>
                                </td>
								<td>${i.places}</td>
								<td>
									<c:choose>
										<c:when test="${i.active }">
											<span class="badge badge-success">Aktivan</span>
										</c:when>
										<c:otherwise>
											<span class="badge badge-error">Neaktivan</span>
										</c:otherwise>
									</c:choose>
								</td>
								
								<td> 
									<a href="${pageContext.request.contextPath}/internships?internshipId=${i.id}${not empty search ? '&search='.concat(search) : ''}"class="btn btn-outline btn-sm">
										Prijave
									</a>
								</td>
							</tr>
						</c:forEach>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>
	</div>
	
	<%-- Pagination --%>
	<jsp:include page="/WEB-INF/jsp/pagination.jsp">
		<jsp:param name="baseQuery" value="search=${search}"/>
	</jsp:include>
	
</div>




<%-- Applications panel --%>
<c:if test="${not empty selectedInternship}">
<div class="card">
    <div class="card-title">
        Prijave — ${selectedInternship.name}
        <span style="font-weight:400;color:var(--gray-500);font-size:0.85rem;">(${selectedInternship.companyName})</span>
        <a href="${pageContext.request.contextPath}/internships" style="float:right;font-size:0.82rem;color:var(--gray-400);text-decoration:none;">✕ Zatvori</a>
    </div>

    <c:if test="${not empty selectedInternship.description}">
        <p style="font-size:0.88rem;color:var(--gray-600);margin-bottom:1rem;">${selectedInternship.description}</p>
    </c:if>

    <c:choose>
        <c:when test="${empty applications}">
            <div class="empty-state">
                <div class="empty-icon">📭</div>
                <p>Nema prijava za ovu praksu.</p>
            </div>
        </c:when>
        <c:otherwise>
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>Student</th>
                            <th>Status</th>
                            <th>Datum prijave</th>
                            <th>CV</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="app" items="${applications}">
                            <tr>
                                <td>
                                    <a href="${pageContext.request.contextPath}/studentDetail?id=${app.studentId}"
                                       style="color:var(--primary);font-weight:600;text-decoration:none;">
                                        ${app.studentName}
                                    </a>
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${app.status eq 'ACCEPTED'}"><span class="badge badge-success">Prihvaćen</span></c:when>
                                        <c:when test="${app.status eq 'REJECTED'}"><span class="badge badge-error">Odbijen</span></c:when>
                                        <c:otherwise><span class="badge badge-warning">Na čekanju</span></c:otherwise>
                                    </c:choose>
                                </td>
                                <td>${app.appliedAt}</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/studentDetail?id=${app.studentId}"
                                       class="btn btn-primary btn-sm">Pregledaj CV</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</c:if>

<jsp:include page="/WEB-INF/jsp/footer.jsp"/>