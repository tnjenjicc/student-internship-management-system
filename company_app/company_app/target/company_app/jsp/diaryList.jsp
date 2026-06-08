<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"
    import="java.util.*, 
    		org.unibl.etf.ip.company_app.model.*, 
    		org.unibl.etf.ip.company_app.service.*"
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<% 

	InternshipService internshipService = new InternshipService();
	ApplicationService applicationService = new ApplicationService();
	WorkDiaryService diaryService = new WorkDiaryService();

	String token = (String) session.getAttribute("token");
	int companyId = (int) session.getAttribute("companyId");

	String successMsg = null;
	String errorMsg = null;


	//prakse
	List<Internship> internships = new ArrayList<>();
	try {
    	internships = internshipService.getByCompany(companyId, token);
	} catch (Exception e) {
    	errorMsg = "Greška pri učitavanju praksi: " + e.getMessage();
	}

	//studenati za odabranu praksu
	List<Application> applications = new ArrayList<>();
	Integer selectedInternshipId = null;
	String internshipIdParam = request.getParameter("internshipId");

	if (internshipIdParam != null && !internshipIdParam.trim().isEmpty()) {
    	try {
        	selectedInternshipId = Integer.parseInt(internshipIdParam);
        	applications = applicationService.getByInternship(selectedInternshipId, token);
    	} catch (Exception e) {
        	errorMsg = "Greška pri učitavanju studenata za odabranu praksu: " + e.getMessage();
    	}
	}

	//dnevnik rada za odabranog studenta
	List<WorkDiary> diary = new ArrayList<>();
	Integer selectedStudentId = null;
	String studentIdParam = request.getParameter("studentId");

	if (selectedInternshipId != null && studentIdParam != null && !studentIdParam.trim().isEmpty()) {
    	try {
        	selectedStudentId = Integer.parseInt(studentIdParam);
        	diary = diaryService.getByStudentAndInternship(selectedStudentId, selectedInternshipId, token);
    	} catch (Exception e) {
        	errorMsg = "Greška pri učitavanju dnevnika rada za odabranog studenta: " + e.getMessage();
    	}
	}

	pageContext.setAttribute("internships", internships);
	pageContext.setAttribute("applications", applications);
	pageContext.setAttribute("diary", diary);
	pageContext.setAttribute("selectedInternshipId", selectedInternshipId);
	pageContext.setAttribute("selectedStudentId", selectedStudentId);
	pageContext.setAttribute("successMsg", successMsg);
	pageContext.setAttribute("errorMsg", errorMsg);
%>




<jsp:include page="./header.jsp">
    <jsp:param name="pageTitle" value="Dnevnik rada"/>
    <jsp:param name="active" value="diary"/>
</jsp:include>


<div class="page-header">
 	<h1 class="page-title">Dnevnik rada studenata</h1>
 	<p class="page-subtitle">Praćenje aktivnosti studenata na praksi</p>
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


<%-- select --%>
<div class="card">
	<div class="card-title">Filtriranje</div>
	<form method="get" action="${pageContext.request.contextPath}/jsp/diary.jsp" class="search-bar">
		<div>
			<label style="display:block;font-size:.8rem;font-weight:600;margin-bottom:.25rem;">Praksa</label>
			<select name="internshipId" style="min-width:220px;" onchange="this.form.submit()">
				<option value="">— Odaberi praksu —</option>
				<c:forEach var="i" items="${internships}">
          			<option value="${i.id}" ${selectedInternshipId eq i.id ? 'selected' : ''}>${i.name}</option>
        		</c:forEach>
			</select>
		</div>
		
		<c:if test="${not empty selectedInternshipId}">
			<div>
				<label style="display:block;font-size:.8rem;font-weight:600;margin-bottom:.25rem;">Student</label>
				<select name="studentId" style="max-width:360px;" onchange="this.form.submit()">
            		<option value="">— Odaberi studenta —</option>
            		<c:forEach var="app" items="${applications}">
                		<c:if test="${app.status eq 'ACCEPTED'}">
               				<option value="${app.studentId}" ${selectedStudentId eq app.studentId ? 'selected' : ''}>${app.studentName}</option>
            			</c:if>
           			</c:forEach>
        		</select>
			</div>
			<input type="hidden" name="internshipId" value="${selectedInternshipId}">
		</c:if>
		
        
	</form>
</div>



<%--dnevnik unosi --%>
<c:if test="${not empty diary}">
<div class="card">
	<div class="card-title">Sedmični unosi</div>
  		<c:forEach var="d" items="${diary}">
    		<div class="week-card">
      			<div class="week-label">Sedmica ${d.week}</div>
      			<div class="week-dates">${d.dateFrom} – ${d.dateTo}</div>
      			<div class="week-activities">${d.activities}</div>
    		</div>
  	</c:forEach>
</div>

<%--link za feedback--%>
<div style="margin-top:1.5rem;">
	<a href="${pageContext.request.contextPath}/jsp/feedback.jsp?internshipId=${selectedInternshipId}&studentId=${selectedStudentId}" class="btn btn-primary">
    	Dodaj feedback
    </a>
</div>
        
</c:if>

<c:if test="${not empty selectedInternshipId and empty diary and not empty selectedStudentId}">
	<div class="card">
    	<div class="empty-state">
      	<div class="empty-icon">📖</div>
      	<p>Student još nije unio zapise u dnevnik rada za ovu praksu.</p>
    	</div>
  	</div>
</c:if>



<jsp:include page="./footer.jsp"/>