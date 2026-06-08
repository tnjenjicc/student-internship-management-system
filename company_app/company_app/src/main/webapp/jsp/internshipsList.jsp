<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"
    import="java.util.*, 
    	org.unibl.etf.ip.company_app.model.*, 
    	org.unibl.etf.ip.company_app.service.*"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>




<%

	InternshipService internshipService = new InternshipService();


    String token = (String) session.getAttribute("token");
    Integer companyId = (Integer) session.getAttribute("companyId");
    
    if (token == null || companyId == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
    
    
    
    String action = request.getParameter("action");
    String successMsg = null;
    String errorMsg = null;
    Internship editInternship = null;
    boolean editMode = false;
    


    if ("delete".equals(action)) {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            internshipService.delete(id, token);
            successMsg = "Praksa uspješno obrisana.";
        } catch (Exception e) {
            errorMsg = "Greška pri brisanju: " + e.getMessage();
        }
    }
    


    if ("edit".equals(action)) {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            editInternship = internshipService.getById(id, token);
            editMode = true;
        } catch (Exception e) {
            errorMsg = "Greška pri učitavanju prakse: " + e.getMessage();
        }
    }
    
    if ("toggle".equals(action)) {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            internshipService.toggleActive(id, token);
            successMsg = "Status prakse izmijenjen.";
        } catch (Exception e) {
            errorMsg = "Greška: " + e.getMessage();
        }
    }
    


    
    if ("POST".equals(request.getMethod())) {
        request.setCharacterEncoding("UTF-8");
        String postAction = request.getParameter("postAction");
        
        if ("save".equals(postAction)) {
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String technology = request.getParameter("technology");
            String periodFrom = request.getParameter("periodFrom");
            String periodTo = request.getParameter("periodTo");
            String conditions = request.getParameter("conditions");
            String places = request.getParameter("places");
            String idParam = request.getParameter("id");
            
            //validacija
            if (name == null || name.trim().isEmpty()) {
                errorMsg = "Naziv prakse je obavezan.";
            } else {
                try {
                    Map<String, Object> data = new HashMap<>();
                    data.put("name", name.trim());
                    data.put("description", description);
                    data.put("technology", technology);
                    data.put("conditions", conditions);
                    if (periodFrom != null && !periodFrom.isBlank()) 
                        data.put("periodFrom", periodFrom);
                    if (periodTo != null && !periodTo.isBlank())   
                        data.put("periodTo", periodTo);
                    data.put("places", Integer.parseInt(places));
                    
                    if (idParam != null && !idParam.trim().isEmpty()) {
                        //update
                        int id = Integer.parseInt(idParam);
                        internshipService.update(id, data, token);
                        successMsg = "Praksa uspješno izmijenjena.";
                    } else {
                        //create
                        internshipService.create(companyId, data, token);
                        successMsg = "Praksa uspješno dodana.";
                    }
                } catch (Exception e) {
                    errorMsg = "Greška pri čuvanju: " + e.getMessage();
                }
            }
        }
    }
    
    //lista prakso
    List<Internship> internships = new ArrayList<>();
    int total = 0;
    int pagee = 1;
    int totalPages = 1;
    String searchQuery = request.getParameter("search");
    
    try {
        List<Internship> allInternships = internshipService.getByCompany(companyId, token);
        


        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            String low = searchQuery.toLowerCase();
            List<Internship> filtered = new ArrayList<>();
            for (Internship i : allInternships) {
                if (i.getName().toLowerCase().contains(low) || 
                    (i.getTechnology() != null && i.getTechnology().toLowerCase().contains(low))) {
                    filtered.add(i);
                }
            }
            allInternships = filtered;
        }
        
        //pagination
        try {
            pagee = Integer.parseInt(request.getParameter("page"));
            if (pagee < 1) 
            	pagee = 1;
        } catch (Exception e) {
            pagee = 1;
        }
        
        int pageSize = 5;
        total = allInternships.size();
        totalPages = (int) Math.ceil((double) total / pageSize);
        int from = (pagee - 1) * pageSize;
        int to = Math.min(from + pageSize, total);
        
        if (from < total) {
            internships = allInternships.subList(from, to);
        }
        
    } catch (Exception e) {
        errorMsg = "Greška pri učitavanju praksi: " + e.getMessage();
    }
    


    request.setAttribute("page", pagee);
    request.setAttribute("totalPages", totalPages);
    request.setAttribute("total", total);
    request.setAttribute("internships", internships);
    request.setAttribute("search", searchQuery);
    request.setAttribute("successMsg", successMsg);
    request.setAttribute("errorMsg", errorMsg);
    request.setAttribute("editMode", editMode);
    request.setAttribute("internship", editInternship);
%>




<jsp:include page="./header.jsp">
    <jsp:param name="pageTitle" value="Prakse"/>
    <jsp:param name="active" value="internships"/>
</jsp:include>

<div class="page-header">
    <div>
        <h1 class="page-title">Naše prakse</h1>
        <p class="page-subtitle">Ukupno: ${total} praksa/e</p>
    </div>
    <button class="btn btn-primary" onclick="openModal('modalAdd')">Dodaj praksu</button>
</div>

<%-- Alerts --%>
<c:if test="${not empty successMsg}">
    <div class="alert alert-success">${successMsg}</div>
</c:if>
<c:if test="${not empty errorMsg}">
    <div class="alert alert-error">${errorMsg}</div>
</c:if>
<c:if test="${not empty param.error}">
    <div class="alert alert-error">${param.error}</div>
</c:if>

<%-- search --%>
<div class="card">
	<form method="get" action="${pageContext.request.contextPath}/jsp/internshipsList.jsp" class="search-bar">
		<input type="text" name="search" placeholder="Pretraži po nazivu ili tehnologiji..." value="${search}" id="searchInput" style="max-width:320px;">
		<button type="text" class="btn btn-secondary">Pretraži</button>
		<c:if test="${not empty search}">
            <a href="${pageContext.request.contextPath}/jsp/internshipsList.jsp" class="btn btn-secondary">Poništi</a>
        </c:if>
	</form>
	
	<div class="table-wrapper" style="margin-top:1.25rem;">
		<table>
			<thead>
				<tr>
					<th>ID</th>
					<th>Naziv</th>
					<th>Tehnologije</th>
					<th>Period</th>
					<th>Mjesta</th>
					<th>Status</th>
					<th>Akcije</th>
				</tr>
			</thead>
			<tbody id="companiesTable">
				<c:choose>
					<c:when test="${empty internships}">
						<tr>
							<td colspan="7" style="text-align:center;color:var(--gray-400);padding:2rem;">
								Nema praksi za prikaz.
							</td>
						</tr>
					</c:when>
					<c:otherwise>
						<c:forEach var="i" items="${internships}">
							<tr>
								<td>${i.id}</td>
								<td><strong>${i.name}</strong></td>
								<td>
                  					<c:if test="${not empty i.technology}">
                    					<c:forEach var="t" items="${i.technology.split(',')}">
                      						<span class="tag">${t.trim()}</span>
                    					</c:forEach>
                  					</c:if>
                				</td>
                				<td style="white-space:nowrap;">${i.periodFrom}<br>${i.periodTo}</td>
                				<td>${i.places}</td>
                				<td>
                  					<c:choose>
                    					<c:when test="${i.active}">
                    						<span class="badge badge-success">Aktivan</span>
                    					</c:when>
                    					<c:otherwise>
                    						<span class="badge badge-gray">Neaktivan</span>
                    					</c:otherwise>
                  					</c:choose>
                				</td>
                				<td>
                  					<div style="display:flex;gap:.4rem;flex-wrap:wrap;">
                    					<a href="${pageContext.request.contextPath}/jsp/internshipsList.jsp?action=edit&id=${i.id}"
   											class="btn btn-secondary btn-sm">Uredi</a>
                    					<a href="${pageContext.request.contextPath}/jsp/internshipsList.jsp?action=delete&id=${i.id}"
                       						class="btn btn-danger btn-sm"
                       						onclick="return confirm('Obrisati praksu ${i.name}?')">Obriši</a>
                       					<a href="${pageContext.request.contextPath}/jsp/internshipsList.jsp?action=toggle&id=${i.id}"
   											class="btn btn-warning btn-sm">${i.active ? 'Deaktiviraj' : 'Aktiviraj'}</a>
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
	<c:set var="baseQuery" value="search=${search}" scope="request"/>
	<jsp:include page="/jsp/pagination.jsp"/>
	
</div>



<%-- ADD INTERNSHIP MODAL --%>
<div class="modal-overlay" id="modalAdd">
	<div class="modal">
		<div class="modal-header">
		
		</div>
		<form method="post" action="${pageContext.request.contextPath}/jsp/internshipsList.jsp" id="formAdd" onsubmit="return validateRequired('formAdd')">
			<input type="hidden" name="postAction" value="save">
			<div class="form-group">
        		<label>Naziv *</label>
        		<input type="text" name="name" required>
        		<span class="field-error" data-err="name"></span>
      		</div>
      		<div class="form-group">
        		<label>Opis *</label>
        		<textarea name="description" rows="3" required></textarea>
        		<span class="field-error" data-err="description"></span>
      		</div>
      		<div class="form-group">
        		<label>Tehnologije (odvojene zarezom)</label>
        		<input type="text" name="technology" placeholder="Java, Angular, Spring Boot, MySQL">
      		</div>
      		
      		<div class="form-row">
        		<div class="form-group">
          			<label>Period od</label>
          			<input type="date" name="periodFrom">
        		</div>
        		<div class="form-group">
          			<label>Period do</label>
          			<input type="date" name="periodTo">
        		</div>
      		</div>
      		
      		<div class="form-row">
        		<div class="form-group">
          			<label>Uslovi</label>
          			<textarea name="conditions" rows="2"></textarea>
        		</div>
        		<div class="form-group">
          			<label>Broj mjesta *</label>
          			<input type="number" name="places" value="1" min="1" required>
        		</div>
        	</div>
			
			<div class="form-action">
				<button type="submit" class="btn btn-primary">Sacuvaj</button>
				<button type="button" class="btn btn-secondary" onClick="closeModal('modalAdd')">Odustani</button>
			</div>
			
            
		</form>
	</div>
</div>


<%-- EDIT INTERNSHIP MODAL --%>
<c:if test="${editMode and not empty internship}">
<div class="modal-overlay open" id="modalEdit">
	<div class="modal">
		<div class="modal-header">
			<span class="modal-title">Uredi praksu</span>
		</div>
		<form method="post" action="${pageContext.request.contextPath}/jsp/internshipsList.jsp" id="formEdit" onsubmit="return validateRequired('formEdit')">
			<input type="hidden" name="postAction" value="save">
			<input type="hidden" name="id" value="${internship.id}">
			<div class="form-group">
        		<label>Naziv *</label>
        		<input type="text" name="name" value="${internship.name}" required>
        		<span class="field-error" data-err="name"></span>
      		</div>
      		
      	<div class="form-group">
        	<label>Opis *</label>
        	<textarea name="description" rows="3" required>${internship.description}</textarea>
        	<span class="field-error" data-err="description"></span>
      	</div>
      
      	<div class="form-group">
        	<label>Tehnologije (odvojene zarezom)</label>
        	<input type="text" name="technology" value="${internship.technology}" placeholder="Java, Angular, Spring Boot, MySQL">
      	</div>
      	
      	<div class="form-row">
        	<div class="form-group">
          		<label>Period od</label>
          		<input type="date" name="periodFrom" value="${internship.periodFrom}">
        	</div>
        	<div class="form-group">
          		<label>Period do</label>
          		<input type="date" name="periodTo" value="${internship.periodTo}">
        	</div>
      	</div>
      
      	<div class="form-row">
       		<div class="form-group">
          		<label>Uslovi</label>
          		<textarea name="conditions" rows="2">${internship.conditions}</textarea>
        	</div>
        	<div class="form-group">
          		<label>Broj mjesta *</label>
          		<input type="number" name="places" value="1" min="1" value="${internship.places}" required>
        	</div>
        </div>
			
			<div class="form-actions">
                <button type="submit" class="btn btn-primary">Sačuvaj izmjene</button>
                <a href="${pageContext.request.contextPath}/jsp/internshipsList.jsp" class="btn btn-secondary">Odustani</a>
        	</div>
		</form>
	</div>
</div>
</c:if>

<jsp:include page="./footer.jsp"/>


