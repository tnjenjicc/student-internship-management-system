<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"
    import="java.util.*, 
    		org.unibl.etf.ip.company_app.model.*, 
    		org.unibl.etf.ip.company_app.service.*"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%

	FeedbackService feedbackService = new FeedbackService();
	InternshipService internshipService = new InternshipService();
	ApplicationService applicationService = new ApplicationService();

    String token = (String) session.getAttribute("token");
    Integer companyId = (Integer) session.getAttribute("companyId");
    
    if (token == null || companyId == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
    
    
    
    
    String successMsg = null;
    String errorMsg = null;


    //dodavanje feedbacka
    if ("POST".equals(request.getMethod())) {
        request.setCharacterEncoding("UTF-8");
        
        String studentIdParam = request.getParameter("studentId");
        String internshipIdParam = request.getParameter("internshipId");
        String comment = request.getParameter("comment");
        String grade = request.getParameter("gradeCompany");
        
        //validacija
        if (studentIdParam == null || studentIdParam.trim().isEmpty() || 
            internshipIdParam == null || internshipIdParam.trim().isEmpty()) {
            errorMsg = "Student i praksa su obavezni.";
        } else if (grade == null || grade.trim().isEmpty()) {
            errorMsg = "Ocjena je obavezna.";
        } else {
            try {
                feedbackService.save(companyId,
                    Integer.parseInt(studentIdParam),
                    Integer.parseInt(internshipIdParam),
                    comment, grade, token);
                successMsg = "Povratna informacija uspješno sačuvana.";
            } catch (Exception e) {
                errorMsg = "Greška pri čuvanju: " + e.getMessage();
            }
        }
    }
    
    //sve prakse kompanije
    List<Internship> internships = new ArrayList<>();
    List<Feedback> feedbacks = new ArrayList<>();
    
    try {
        internships = internshipService.getByCompany(companyId, token);
        feedbacks = feedbackService.getByCompany(companyId, token);
    } catch (Exception e) {
        errorMsg = "Greška pri učitavanju praksi kompamije: " + e.getMessage();
    }
    
    //feedback  za odabranu praksu
    List<Feedback> filteredFeedbacks = new ArrayList<>();
    List<Application> acceptedApplications = new ArrayList<>();
    Integer selectedInternshipId = null;
    String internshipIdParam = request.getParameter("internshipId");
    
    if (internshipIdParam != null && !internshipIdParam.trim().isEmpty()) {
        try {
            selectedInternshipId = Integer.parseInt(internshipIdParam);


            for (Feedback f : feedbacks) {
                if (f.getInternshipId() == selectedInternshipId) {
                    filteredFeedbacks.add(f);
                }
            }
            
            //prihvaceni studenti
            List<Application> applications = applicationService.getByInternship(selectedInternshipId, token);
            for (Application a : applications) {
                if ("ACCEPTED".equals(a.getStatus())) {
                    acceptedApplications.add(a);
                }
            }
            
        } catch (Exception e) {
            errorMsg = "Greška pri učitavanju: " + e.getMessage();
        }
    }


    
    String preselectedStudentId = request.getParameter("studentId");
    


    pageContext.setAttribute("internships", internships);
    pageContext.setAttribute("feedbacks", feedbacks);
    pageContext.setAttribute("filteredFeedbacks", filteredFeedbacks);
    pageContext.setAttribute("acceptedApplications", acceptedApplications);
    pageContext.setAttribute("selectedInternshipId", selectedInternshipId);
    pageContext.setAttribute("preselectedStudentId", preselectedStudentId);
    pageContext.setAttribute("successMsg", successMsg);
    pageContext.setAttribute("errorMsg", errorMsg);
%>


<jsp:include page="./header.jsp">
    <jsp:param name="pageTitle" value="Ocjenjivanje studenata"/>
    <jsp:param name="active" value="feedback"/>
</jsp:include>

<div class="page-header">
	<div>
		<h1 class="page-title">Ocjenjivanje studenata</h1>
		<p class="page-subtitle">Unesite komentare i ocjene za studente na praksi</p>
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
	<form method="get" action="${pageContext.request.contextPath}/jsp/feedback.jsp" class="search-bar">
		<select name="internshipId" style="max-width:360px;">
            <option value="">— Odaberi praksu —</option>
            <c:forEach var="i" items="${internships}">
                <option value="${i.id}" ${selectedInternshipId eq i.id ? 'selected' : ''}>${i.name}</option>
            </c:forEach>
        </select>
        <button type="submit" class="btn btn-primary">Prikaži</button>
        
	</form>
</div>

<c:if test="${not empty selectedInternshipId}">

	<%--forma za unos novog ocjenjivanja --%>
	<div>
		<div class="card" style="margin-bottom:0;">
			<div class="card-title">
				Nova povratna informacija
			</div>
		
			<c:choose>
				<c:when test="${empty acceptedApplications}">
					<p style="color:var(--gray-400);font-size:0.88rem;">
                        Nema prihvaćenih studenata za ovu praksu.
                    </p>
				</c:when>
				<c:otherwise>
					<form method="post" action="${pageContext.request.contextPath}/jsp/feedback.jsp" id="formFeedback" onsubmit="return validateFeedback()">
						<input type="hidden" name="internshipId" value="${selectedInternshipId}">
						
						
						
						<div class="form-group">
							<label>Student *</label>
							<select name="studentId" id="fbStudentId" required>
								<option value="">— Odaberi studenta —</option>
                                <c:forEach var="app" items="${acceptedApplications}">
                                    <option value="${app.studentId}">${app.studentName}</option>
                                </c:forEach>
							</select>
							<span class="field-error" id="err-student"></span>
						</div>
							
						<div class="form-group">
							<label>Ocjena (1 - 10) *</label>
							<select name="gradeCompany" id="fbGrade" required>
								<option value="">— Ocjena —</option>
                                <option value="10">10 — Izvanredan</option>
                                <option value="9">9 — Odličan</option>
                                <option value="8">8 — Vrlo dobar</option>
                                <option value="7">7 — Dobar</option>
                                <option value="6">6 — Dovoljan</option>
                                <option value="5">5 — Nedovoljan</option>
							</select>
							<span class="field-error" id="err-grade"></span>
						</div>
						
						<div class="form-group">
							<label>Komentar / povratna informacija</label>
							<textarea name="comment" rows="4" placeholder="Unesite komentar..."></textarea>
						</div>
						
						<div class="form-action">
							<button type="submit" class="btn btn-primary">Sačuvaj ocjenu</button>
						</div>
						
						
					</form>
				</c:otherwise>
			</c:choose>
		</div>


		<%-- pregled dosadasnjih ocjena --%>
		<div>
			<div class="card" style="margin-bottom:0;">
				<div class="card-title">
					Unijete povratne informacije
				</div>
		
				<c:choose>
					<c:when test="${empty filteredFeedbacks}">
						<div class="empty-state">
          					<p>Još nema unesenih ocjena za ovu praksu.</p>
						</div>
					</c:when>
					<c:otherwise>
						<div class="table-wrapper" style="margin-top:1.25rem;">
							<table>
								<thead>
									<tr>
										<th>Student</th>
										<th>Ocjena (kompanija)</th>
										<th>Ocjena (fakultet)</th>
										<th>Komentar</th>
										<th>Izmijenjeno</th>
									</tr>
								</thead>
								<tbody>
									<c:forEach var="f" items="${filteredFeedbacks}">
                						<tr>
                  							<td><strong>${f.studentName}</strong></td>
                  							<td>
                    							<c:choose>
                    								<c:when test="${f.gradeCompany > 0}">
                        								<span class="badge ${f.gradeCompany >= 8 ? 'badge-success' : f.gradeCompany >= 6 ? 'badge-warning' : 'badge-error'}">
                          									${f.gradeCompany}/10
                        								</span>
                      								</c:when>
                      								<c:otherwise>
                      									<span class="badge badge-gray">—</span>
                      								</c:otherwise>
                    							</c:choose>
                  							</td>
                  							<td>
                    							<c:choose>
                      								<c:when test="${f.gradeFaculty > 0}">
                        								<span class="badge ${f.gradeFaculty >= 8 ? 'badge-success' : f.gradeFaculty >= 6 ? 'badge-warning' : 'badge-error'}">
                         									 ${f.gradeFaculty}/10
                        								</span>
                      								</c:when>
                      								<c:otherwise>
                      									<span class="badge badge-gray">—</span>
                      								</c:otherwise>
                    							</c:choose>
                  							</td>
                  							<td style="max-width:300px;font-size:.85rem;">
                    							<c:choose>
                      								<c:when test="${not empty f.comment}">${f.comment}</c:when>
                      								<c:otherwise>
                      									<span style="color:var(--gray-400);">—</span>
                      								</c:otherwise>
                    							</c:choose>
                  							</td>
                  							<td style="white-space:nowrap;font-size:.82rem;color:var(--gray-500);">
                  								${f.updatedAt}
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






<script>
function validateFeedback() {
	
	var valid = true;
	var student = document.getElementById('fbStudentId');
	var grade = document.getElementById('fbGrade');
	
	document.getElementById('err-student').textContent = '';
	document.getElementById('err-grade').textContent   = '';
	
	if(!student.value) {
		document.getElementById('err-student').textContent = 'Odaberite studenta.';
		valid = false;
	}
	
	if(!grade.value) {
		document.getElementById('err-grade').textContent = 'Odaberite ocjenu.';
		valid = false;
	}
	
	return valid;
	
	  
}

</script>




<jsp:include page="./footer.jsp"/>