<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/header.jsp">
    <jsp:param name="pageTitle" value="Kompanije"/>
    <jsp:param name="active" value="companies"/>
</jsp:include>

<div class="page-header">
    <div>
        <h1 class="page-title">Kompanije</h1>
        <p class="page-subtitle">Ukupno: ${total} kompanija/e</p>
    </div>
    <button class="btn btn-primary" onclick="openModal('modalAdd')">Dodaj kompaniju</button>
</div>

<%-- Alerts --%>
<c:if test="${not empty successMsg}">
    <div class="alert alert-success">✓ ${successMsg}</div>
</c:if>
<c:if test="${not empty errorMsg}">
    <div class="alert alert-error">✗ ${errorMsg}</div>
</c:if>
<c:if test="${not empty param.error}">
    <div class="alert alert-error">✗ ${param.error}</div>
</c:if>

<%-- search --%>
<div class="card">
	<form method="get" action="${pageContext.request.contextPath}/companies" class="search-bar">
		<input type="text" name="search" placeholder="Pretraži po nazivu ili adresi..." value="${search}" id="searchInput" style="max-width:320px;">
		<button type="text" class="btn btn-secondary">Pretraži</button>
		<c:if test="${not empty search}">
            <a href="${pageContext.request.contextPath}/companies" class="btn btn-secondary">Poništi</a>
        </c:if>
	</form>
	
	<div class="table-wrapper" style="margin-top:1.25rem;">
		<table>
			<thead>
				<tr>
					<th>ID</th>
					<th>Naziv</th>
					<th>Adresa</th>
					<th>Web site</th>
					<th>Status</th>
					<th>Dodano</th>
					<th>Akcije</th>
				</tr>
			</thead>
			<tbody id="companiesTable">
				<c:choose>
					<c:when test="${empty companies}">
						<tr>
							<td colspan="7" style="text-align:center;color:var(--gray-400);padding:2rem;">
								Nema kompanija za prikaz.
							</td>
						</tr>
					</c:when>
					<c:otherwise>
						<c:forEach var="c" items="${companies}">
							<tr>
								<td>${c.id}</td>
								<td><strong>${c.name}</strong></td>
								<td>${not empty c.address ? c.address : '—'}</td>
								<td>
									<c:if test="${not empty c.webSite}">
                                        <a href="${c.webSite}" target="_blank" style="color:var(--primary);">${c.webSite}</a>
                                    </c:if>
                                    <c:if test="${empty c.webSite}">—</c:if>
								</td>
								<td>
									<c:choose>
										<c:when test="${c.active }">
											<span class="badge badge-success">Aktivan</span>
										</c:when>
										<c:otherwise>
										<span class="badge badge-error">Neaktivan</span>
										</c:otherwise>
									</c:choose>
								</td>
								<td>${c.createdAt}</td>
								<td>
									<div style="display:flex;gap:0.4rem;flex-wrap:wrap;">
                                        <a href="${pageContext.request.contextPath}/companies?action=edit&id=${c.id}" class="btn btn-secondary btn-sm">Uredi</a>
                                        <c:choose>
                                            <c:when test="${c.active}">
                                                <a href="${pageContext.request.contextPath}/companies?action=toggle&id=${c.id}&active=false" class="btn btn-warning btn-sm"
                                                   onclick="return confirmAction('Deaktivirati kompaniju ${c.name}?')">Deaktiviraj</a>
                                            </c:when>
                                            <c:otherwise>
                                                <a href="${pageContext.request.contextPath}/companies?action=toggle&id=${c.id}&active=true" class="btn btn-success btn-sm"
                                                   onclick="return confirmAction('Aktivirati kompaniju ${c.name}?')">Aktiviraj</a>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
								</td>
							</tr>
						</c:forEach>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>
	</div>
	
	<%--pagination --%>
	<jsp:include page="/WEB-INF/jsp/pagination.jsp">
		<jsp:param name="baseQuery" value="search=${search}"/>
	</jsp:include>
	
</div>



<%-- ADD COMPANY MODAL --%>
<div class="modal-overlay" id="modalAdd">
	<div class="modal">
		<div class="modal-header">
		
		</div>
		<form method="post" action="${pageContext.request.contextPath}/companies" id="formAdd" onsubmit="return validateRequired('formAdd')">
			<div class="form-row">
				<div class="form-group">
					<label>Naziv kompanije *</label>
					<input type="text" name="name" required>
					<span class="field-error" data-err="name"></span>
				</div>
				
				<div class="form-group">
					<label>Adresa</label>
					<input type="text" name="address">
				</div>
			</div>
			
			<div class="form-group">
				<label>Opis</label>
				<textarea rows="3" name="description"></textarea>	
			</div>
			
			<div class="form-group">
				<label>Web stranica</label>
				<input type="text" name="webSite" placeholder="https://...">
			</div>
		
			
			<hr style="margin:1rem 0;border-color:var(--gray-100);">
            <p style="font-size:0.82rem;color:var(--gray-500);margin-bottom:0.75rem;">
                Podaci za prijavu (korisnički nalog za aplikaciju kompanija)
            </p>
            
            
            <div class="form-row">
				<div class="form-group">
					<label>Korisničko ime *</label>
					<input type="text" name="username" required>
					<span class="field-error" data-err="username"></span>
				</div>
				
				<div class="form-group">
					<label>Lozinka *</label>
					<input type="password" name="password" required>
					<span class="field-error" data-err="password"></span>
				</div>
			</div>
			
			<div class="form-action">
				<button type="submit" class="btn btn-primary">Sačuvaj</button>
				<button type="button" class="btn btn-secondary" onClick="closeModal('modalAdd')">Odustani</button>
			</div>
			
            
		</form>
	</div>
</div>


<%-- EDIT COMPANY MODAL --%>
<c:if test="${editMode and not empty company}">
<div class="modal-overlay open" id="modalEdit">
	<div class="modal">
		<div class="modal-header">
			<span class="modal-title">Uredi kompaniju</span>
		</div>
		<form method="post" action="${pageContext.request.contextPath}/companies" id="formEdit" onsubmit="return validateRequired('formEdit')">
			<input type="hidden" name="id" value="${company.id}">
			<div class="form-row">
				<div class="form-group">
					<label>Naziv kompanije *</label>
                    <input type="text" name="name" value="${company.name}" required>
                    <span class="field-error" data-err="name"></span>
				</div>
				<div class="form-group">
                    <label>Adresa</label>
                    <input type="text" name="address" value="${company.address}">
                </div>
			</div>
			
			<div class="form-group">
				<label>Opis</label>
				<textarea rows="3" name="description">${company.description}</textarea>	
			</div>
			
			<div class="form-group">
				<label>Web stranica</label>
				<input type="text" name="webSite" placeholder="https://..." value="${company.webSite}">
			</div>
			
			<div class="form-actions">
                <button type="submit" class="btn btn-primary">Sačuvaj izmjene</button>
                <a href="${pageContext.request.contextPath}/companies" class="btn btn-secondary">Odustani</a>
            </div>
		</form>
	</div>
</div>
</c:if>

<jsp:include page="/WEB-INF/jsp/footer.jsp"/>


