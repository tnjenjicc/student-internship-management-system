<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/header.jsp">
    <jsp:param name="pageTitle" value="Studenti"/>
    <jsp:param name="active" value="students"/>
</jsp:include>

<div class="page-header">
    <div>
        <h1 class="page-title">Studenti</h1>
        <p class="page-subtitle">Ukupno: ${total} student/a</p>
    </div>
    <div style="display:flex;gap:0.5rem;flex-wrap:wrap;">
    	<button class="btn btn-primary" onclick="openModal('modalImport')">Uvezi CSV</button>
    	<button class="btn btn-secondary" onclick="openModal('modalAdd')">Dodaj studenta</button>
    </div>
</div>

<%-- Alerts --%>
<c:if test="${not empty successMsg}">
    <div class="alert alert-success">${successMsg}</div>
</c:if>
<c:if test="${not empty errorMsg}">
    <div class="alert alert-error">${errorMsg}</div>
</c:if>
<c:if test="${not empty param.success}">
	<div class="alert alert-success">${param.success}</div>
</c:if>
<c:if test="${not empty param.error}">
    <div class="alert alert-error">${param.error}</div>
</c:if>

<%-- search --%>
<div class="card">
	<form method="get" action="${pageContext.request.contextPath}/students" class="search-bar">
		<input type="text" name="search" placeholder="Pretrazi po imenu, emailu ili korisnickom imenu" value="${search}" id="searchInput" style="max-width:360px;">
		<button type="submit" class="btn btn-secondary">Pretraži</button>
		<c:if test="${not empty search}">
            <a href="${pageContext.request.contextPath}/students" class="btn btn-secondary">Poništi</a>
        </c:if>
	</form>
	
	<div class="table-wrapper" style="margin-top:1.25rem;">
		<table>
			<thead>
				<tr>
					<th>ID</th>
					<th>Ime i prezime</th>
					<th>Kor. ime</th>
					<th>Datum rođenja</th>
					<th>Email</th>
					<th>Telefon</th>
					<th>Adresa</th>
					<th>Akcije</th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${empty students}">
						<tr>
							<td colspan="8" style="text-align:center;color:var(--gray-400);padding:2rem;">
								Nema studenata za prikaz.
							</td>
						</tr>
					</c:when>
					<c:otherwise>
						<c:forEach var="s" items="${students}">
							<tr>
								<td>${s.id}</td>
								<td><strong>${s.firstName} ${s.lastName}</strong></td>
								<td><span style="font-family:monospace;font-size:0.82rem;">${s.username}</span></td>
								<td>${not empty s.birthDate ? s.birthDate : '—'}</td>
								<td>${s.email}</td>
								<td>${not empty s.phone ? s.phone : '—'}</td>
								<td>${not empty s.address ? s.address : '—'}</td>
								
								
								<td>
                                    <div style="display:flex;gap:0.4rem;flex-wrap:wrap;">
                                        <a href="${pageContext.request.contextPath}/studentDetail?id=${s.id}" class="btn btn-primary btn-sm">Detalji</a>
                                        <a href="${pageContext.request.contextPath}/students?action=edit&id=${s.id}" class="btn btn-secondary btn-sm">Uredi</a>
                                        <a href="${pageContext.request.contextPath}/students?action=delete&id=${s.id}" class="btn btn-danger btn-sm"
                                           onclick="return confirmAction('Obrisati studenta ${s.firstName} ${s.lastName}?')">Obriši</a>
                                    </div>
                                </td>
							</tr>
						</c:forEach>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>
	</div>
	
	<%-- pagination --%>
	<jsp:include page="/WEB-INF/jsp/pagination.jsp">
		<jsp:param name="baseQuery" value="search=${search}"/>
	</jsp:include>
	
</div>



<%-- ADD STUDENT MODAL --%>
<div class="modal-overlay" id="modalAdd">
	<div class="modal">
		<div class="modal-header">
			<span class="modal-title">Dodaj novog studenta</span>
		</div>
		<form method="post" action="${pageContext.request.contextPath}/students" id="formAdd" onsubmit="return validateRequired('formAdd')">
			<div class="form-row">
				<div class="form-group">
					<label>Ime *</label>
					<input type="text" name="firstName" required>
					<span class="field-error" data-err="firstName"></span>
				</div>
				
				<div class="form-group">
					<label>Prezime *</label>
					<input type="text" name="lastName" required>
					<span class="field-error" data-err="lastName"></span>
				</div>
				
				<div class="form-group">
					<label>Datum rođenja</label>
					<input type="date" name="birthDate">
				</div>
				
			</div>
			
			<div class="form-row">
				<div class="form-group">
					<label>Email *</label>
					<input type="email" name="email" required>
					<span class="field-error" data-err="email"></span>
				</div>
				
				<div class="form-group">
					<label>Telefon</label>
					<input type="tel" name="phone">
				</div>
				
				<div class="form-group">
					<label>Adresa</label>
					<input type="text" name="address">
				</div>
			</div>
			
			
			<hr style="margin:1rem 0;border-color:var(--gray-100);">
            <p style="font-size:0.82rem;color:var(--gray-500);margin-bottom:0.75rem;">
                Podaci za prijavu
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


<%-- EDIT STUDENT MODAL --%>
<c:if test="${not empty editStudent}">
<div class="modal-overlay open" id="modalEdit">
	<div class="modal">
		<div class="modal-header">
			<span class="modal-title">Uredi studenta</span>
		</div>
		<form method="post" action="${pageContext.request.contextPath}/students" id="formEdit" onsubmit="return validateRequired('formEdit')">
			<input type="hidden" name="id" value="${editStudent.id}">
			<div class="form-row">
				<div class="form-group">
					<label>Ime *</label>
					<input type="text" name="firstName" value="${editStudent.firstName}" required>
					<span class="field-error" data-err="firstName"></span>
				</div>
				
				<div class="form-group">
					<label>Prezime *</label>
					<input type="text" name="lastName" value="${editStudent.lastName}" required>
					<span class="field-error" data-err="lastName"></span>
				</div>
				
				<div class="form-group">
					<label>Datum rođenja</label>
					<input type="date" name="birthDate" value="${editStudent.birthDate}">
				</div>
				
			</div>
			
			<div class="form-row">
				<div class="form-group">
					<label>Email *</label>
					<input type="email" name="email" value="${editStudent.email}" required>
					<span class="field-error" data-err="email"></span>
				</div>
				
				<div class="form-group">
					<label>Telefon</label>
					<input type="tel" name="phone" value="${editStudent.phone}">
				</div>
				
				<div class="form-group">
					<label>Adresa</label>
					<input type="text" name="address" value="${editStudent.address}">
				</div>
			</div>
			
			<div class="form-actions">
                <button type="submit" class="btn btn-primary">Sačuvaj izmjene</button>
                <a href="${pageContext.request.contextPath}/students" class="btn btn-secondary">Odustani</a>
            </div>
		</form>
	</div>
</div>
</c:if>


<%-- csv import modal --%>
<div class="modal-overlay" id="modalImport">
	<div class="modal">
		<div class="modal-header">
			<span class="modal-title">Uvezi studente iz CSV fajla</span>
		</div>
		
		<p style="font-size:0.85rem;color:var(--gray-500);margin-bottom:1rem;">
            CSV format: <code>username, password, firstName, lastName, email, phone, address, birthDate</code><br>
        </p>
        
        <form method="post" action="${pageContext.request.contextPath}/studentImport" enctype="multipart/form-data" id="formImport"
              onsubmit="return document.getElementById('csvFile').files.length > 0 || (alert('Odaberite CSV fajl.'), false)">
            <div class="import-section">
                <label class="btn btn-secondary" style="cursor:pointer;">
    <span id="csvLabel">Odaberi CSV fajl</span>
    <input type="file" id="csvFile" name="csvFile" accept=".csv" style="display:none;"
           onchange="document.getElementById('csvLabel').textContent = this.files[0]?.name || 'Odaberi CSV fajl'">
</label>
                <button type="submit" class="btn btn-primary">Uvezi</button>
            </div>
        </form>
        
        <button type="button" class="btn btn-secondary" onclick="closeModal('modalImport')">Zatvori</button>
	</div>
</div>



<jsp:include page="/WEB-INF/jsp/footer.jsp"/>


