<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"
    import="java.util.*, 
    		org.unibl.etf.ip.company_app.model.*, 
    		org.unibl.etf.ip.company_app.service.*"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>



<%

	ApplicationService applicationService = new ApplicationService();
	InternshipService internshipService = new InternshipService();
	CVService cvService = new CVService();

	
	String token = (String) session.getAttribute("token");
	Integer companyId = (Integer) session.getAttribute("companyId");

	if (token == null || companyId == null) {
    	response.sendRedirect(request.getContextPath() + "/login");
    	return;
	}



	String successMsg = null;
	String errorMsg = null;
	String cvError = null;

	//prihvatanje/odbijanje prijave
	if ("POST".equals(request.getMethod())) {
    	request.setCharacterEncoding("UTF-8");
    	String action = request.getParameter("action");
    
    	try {
        	int applicationId = Integer.parseInt(request.getParameter("applicationId"));
        	String status = "accept".equals(action) ? "ACCEPTED" : "REJECTED";
        
        	Application updated = applicationService.updateStatus(applicationId, status, token);
       		successMsg = "accept".equals(action) ? "Prijava prihvacena." : "Prijava odbijena.";
        
    	} catch (Exception e) {
        	errorMsg = "Greška pri ažuriranju: " + e.getMessage();
    	}
	}

	//lists praksi kompanije
	List<Internship> internships = new ArrayList<>();
	try {
    	internships = internshipService.getByCompany(companyId, token);
	} catch (Exception e) {
    	errorMsg = "Greška pri učitavanju praksi: " + e.getMessage();
	}

	//prijave za odabranu praksu
	List<Application> applications = new ArrayList<>();
	Integer selectedInternshipId = null;
	String internshipIdParam = request.getParameter("internshipId");

	if (internshipIdParam != null && !internshipIdParam.trim().isEmpty()) {
    	try {
        	selectedInternshipId = Integer.parseInt(internshipIdParam);
        	applications = applicationService.getByInternship(selectedInternshipId, token);
        
        	
        	String searchQuery = request.getParameter("search");
        	if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            	String low = searchQuery.toLowerCase();
            	List<Application> filtered = new ArrayList<>();
            	for (Application a : applications) {
                	if (a.getStudentName() != null && a.getStudentName().toLowerCase().contains(low)) {
                    	filtered.add(a);
                	}
            	}
            	applications = filtered;
            	pageContext.setAttribute("search", searchQuery);
        	}
        
    	} catch (Exception e) {
        	errorMsg = "Greška pri učitavanju prijava: " + e.getMessage();
    	}
	}

	//cv
	Map<?, ?> cv = null;
	String cvStudentId = request.getParameter("cvStudentId");
	if (cvStudentId != null && !cvStudentId.trim().isEmpty()) {
    	try {
        	cv = cvService.getByStudent(Integer.parseInt(cvStudentId), token);
        	pageContext.setAttribute("cv", cv);
        	pageContext.setAttribute("cvStudentId", cvStudentId);
    	} catch (Exception e) {
        	cvError = "CV nije pronađen.";
    	}
	}
	
    int total = 0;
    int pagee = 1;
    int totalPages = 1;
	
	try {
        pagee = Integer.parseInt(request.getParameter("page"));
        if (pagee < 1) 
        	pagee = 1;
    } catch (Exception e) {
        pagee = 1;
    }
    
    int pageSize = 5;
    total = applications.size();
    totalPages = (int) Math.ceil((double) total / pageSize);
    int from = (pagee - 1) * pageSize;
    int to = Math.min(from + pageSize, total);
    
    if (from < total) {
        applications = applications.subList(from, to);
    }
    

    request.setAttribute("internships", internships);
    request.setAttribute("applications", applications);
    request.setAttribute("selectedInternshipId", selectedInternshipId);
    request.setAttribute("successMsg", successMsg);
    request.setAttribute("errorMsg", errorMsg);
    request.setAttribute("cvError", cvError);
    request.setAttribute("page", pagee);
    request.setAttribute("totalPages", totalPages);
    request.setAttribute("total", total);
%>




<jsp:include page="./header.jsp">
    <jsp:param name="pageTitle" value="Prijave studenata"/>
    <jsp:param name="active" value="applications"/>
</jsp:include>


<div class="page-header">
    <div>
        <h1 class="page-title">Prijave studenata</h1>
        <p class="page-subtitle">Pregled prijavljenih studenata na prakse</p>
    </div>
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



<%-- internship select --%>
<div class="card">
	<div class="card-title">Odaberi praksu</div>
	<form method="get" action="${pageContext.request.contextPath}/jsp/applicationsList.jsp" class="search-bar">
		<select name="internshipId" style="max-width:360px;">
            <option value="">— Odaberi praksu —</option>
            <c:forEach var="i" items="${internships}">
                <option value="${i.id}" ${selectedInternshipId eq i.id ? 'selected' : ''}>${i.name}</option>
            </c:forEach>
        </select>
        <button type="submit" class="btn btn-primary">Prikaži</button>
	</form>
</div>



<%-- Lista prijava --%>
<c:if test="${not empty selectedInternshipId}">
	<div class="card">
  		<div class="card-title">Prijavljeni studenti</div>
  			<form method="get" action="${pageContext.request.contextPath}/jsp/applicationsList.jsp" class="search-bar" style="margin-bottom:1rem;">
    			<input type="hidden" name="internshipId" value="${selectedInternshipId}">
    			<input type="text" name="search" value="${search}" placeholder="Pretraži po imenu studenta..." style="max-width:280px;">
    			<button type="submit" class="btn btn-secondary">Pretraži</button>
    			<c:if test="${not empty search}">
      				<a href="${pageContext.request.contextPath}/jsp/applicationsList.jsp?internshipId=${selectedInternshipId}" class="btn btn-secondary">Poništi</a>
    			</c:if>
  			</form>
	
			<c:choose>
    			<c:when test="${empty applications}">
      				<div class="empty-state">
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
            				<th>Akcije</th>
          				</tr>
          			</thead>
          			<tbody>
            			<c:forEach var="app" items="${applications}">
              				<tr>
                				<td><strong>${app.studentName}</strong></td>
                				<td>
                  					<c:choose>
                    					<c:when test="${app.status eq 'ACCEPTED'}"><span class="badge badge-success">Prihvaćen</span></c:when>
                    					<c:when test="${app.status eq 'REJECTED'}"><span class="badge badge-error">Odbijen</span></c:when>
                    					<c:otherwise><span class="badge badge-warning">Na čekanju</span></c:otherwise>
                  					</c:choose>
                				</td>
                				<td>${app.appliedAt}</td>
                				<td>
                  					<a href="${pageContext.request.contextPath}/jsp/applicationsList.jsp?internshipId=${selectedInternshipId}&cvStudentId=${app.studentId}"
                     				class="btn btn-outline btn-sm">Pregledaj CV</a>
                  					<a href="${pageContext.request.contextPath}/cvPdf?studentId=${app.studentId}&name=${app.studentName}"
                     				class="btn btn-secondary btn-sm" target="_blank">Preuzmi PDF</a>
                				</td>
                				<td>
                  					<c:if test="${app.status eq 'PENDING' or app.status eq 'REJECTED'}">
                    					<form method="post" action="${pageContext.request.contextPath}/jsp/applicationsList.jsp" style="display:inline;">
                      						<input type="hidden" name="applicationId" value="${app.id}">
                      						<input type="hidden" name="internshipId"  value="${selectedInternshipId}">
                     						<input type="hidden" name="action"        value="accept">
                      						<button type="submit" class="btn btn-success btn-sm">Prihvati</button>
                    					</form>
                  					</c:if>
                  					
                  					<c:if test="${app.status eq 'PENDING' or app.status eq 'ACCEPTED'}">
                    					<form method="post" action="${pageContext.request.contextPath}/jsp/applicationsList.jsp" style="display:inline;">
                      						<input type="hidden" name="applicationId" value="${app.id}">
                      						<input type="hidden" name="internshipId"  value="${selectedInternshipId}">
                      						<input type="hidden" name="action"        value="reject">
                      						<button type="submit" class="btn btn-danger btn-sm" onclick="return confirm('Odbiti prijavu studenta ${app.studentName}?')">Odbij</button>
                    					</form>
                  					</c:if>
                				</td>
              				</tr>
            			</c:forEach>
          			</tbody>
        		</table>
      		</div>
      		
			<%--pagination --%>
			<c:set var="baseQuery" value="search=${search}" scope="request"/>
			<jsp:include page="/jsp/pagination.jsp"/>

    	</c:otherwise>
	</c:choose>
	
</div>


<%-- CV panel --%>
<c:if test="${not empty cv}">
	<div class="card">
  		<div class="card-title">
    		CV studenta
    		<a href="${pageContext.request.contextPath}/cvPdf?studentId=${cvStudentId}"
       			class="btn btn-secondary btn-sm" style="float:right;" target="_blank">Preuzmi PDF</a>
  		</div>

  		<c:if test="${not empty cv.summary}">
    		<div class="cv-section">
      			<div class="cv-section-title">Kratki opis</div>
      			<p style="font-size:.9rem;color:var(--gray-700);">${cv.summary}</p>
    		</div>
  		</c:if>

  		<c:if test="${not empty cv.education}">
    		<div class="cv-section">
      			<div class="cv-section-title">Obrazovanje</div>
      			<c:forEach var="e" items="${cv.education}">
        			<div class="cv-entry">
          				<div class="cv-entry-title">${e.institution} — ${e.degree}</div>
          				<div class="cv-entry-sub">${e.major} · ${e.startYear}–${e.endYear}</div>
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
      			<c:forEach var="sk" items="${cv.skills}">
        			<span class="tag">${sk.name}<c:if test="${not empty sk.level}"> · ${sk.level}</c:if></span>
      			</c:forEach>
    		</div>
  		</c:if>

  		<c:if test="${not empty cv.interests}">
    		<div class="cv-section">
      			<div class="cv-section-title">Interesovanja</div>
      			<c:forEach var="it" items="${cv.interests}">
        		<span class="tag" style="background:var(--gray-100);color:var(--gray-700);">${it.name}</span>
      		</c:forEach>
    		</div>
  		</c:if>
	</div>
</c:if>
</c:if> 

<jsp:include page="./footer.jsp"/>


