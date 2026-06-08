<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"
    import="java.util.*, org.unibl.etf.ip.company_app.util.ApiClient, java.io.*"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>




<% 
	String token = (String) request.getSession().getAttribute("token");
	int userId = (int) request.getSession().getAttribute("userId");
	
	String successMsg = "";
    String errorMsg = "";

    if ("POST".equalsIgnoreCase(request.getMethod())) {
        request.setCharacterEncoding("UTF-8");
        
        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");
        
        // validacija
        if (newPassword == null || newPassword.length() < 6) {
            errorMsg = "Nova lozinka mora imati najmanje 6 karaktera.";
        } else if (!newPassword.equals(confirmPassword)) {
            errorMsg = "Lozinke se ne podudaraju.";
        } else if (currentPassword == null || currentPassword.isBlank()) {
            errorMsg = "Trenutna lozinka je obavezna.";
        } else {
            try {
            	ApiClient.put("/users/" + userId + "/password",
                        Map.of("currentPassword", currentPassword, "newPassword", newPassword),
                        Map.class, token);
                    successMsg = "Lozinka je uspješno promijenjena.";
                
                successMsg = "Lozinka je uspješno promijenjena.";
            } catch (IOException e) {
                errorMsg = "Greška pri promjeni lozinke: " + e.getMessage();
            }
        }
    }
    
    pageContext.setAttribute("successMsg", successMsg);
    pageContext.setAttribute("errorMsg", errorMsg);
%>




<jsp:include page="./header.jsp">
    <jsp:param name="pageTitle" value="Promjena lozinke"/>
    <jsp:param name="active" value="password"/>
</jsp:include>

<div class="page-header">
	<div>
		<h1 class="page-title">Promjena lozinke</h1>
		<p class="page-subtitle">Ažuriranje pristupne lozinke</p>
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


<div class="card" style="max-width:480px">
	<div class="card-title">Nova lozinka</div>
	<form method="post" action="${pageContext.request.contextPath}/jsp/password.jsp" id="formPassword" onsubmit="return validatePassword()">
		<div class="form-group">
          <label>Trenutna lozinka *</label>
          <input type="password" name="currentPassword" id="currentPassword" required>
          <span class="field-error" id="err-current"></span>
        </div>
        <div class="form-group">
          <label>
          		Nova lozinka *
          		<small style="font-weight:400;color:var(--gray-400);">
          			(min. 6 karaktera)
          		</small>
          	</label>
          <input type="password" name="newPassword" id="newPassword" required>
          <span class="field-error" id="err-new"></span>
        </div>
        <div class="form-group">
          <label>Potvrda nove lozinke *</label>
          <input type="password" name="confirmPassword" id="confirmPassword" required>
          <span class="field-error" id="err-confirm"></span>
        </div>
        <div class="form-actions">
      		<button type="submit" class="btn btn-primary">Promijeni lozinku</button>
      		<a href="${pageContext.request.contextPath}/internships" class="btn btn-secondary">Odustani</a>
    	</div>
	</form>
</div>




<%--klijentska validacija --%>
<script>
function validatePassword() {
	var valid = true;
	var current = document.getElementById('currentPassword');
	var newPswd = document.getElementById('newPassword');
	var confirm = document.getElementById('confirmPassword');
	
	['err-current','err-new','err-confirm'].forEach(function(id){
	    document.getElementById(id).textContent = '';
	});
	[current, newswd, confirm].forEach(function(el){ el.classList.remove('invalid'); });

	if (!current.value.trim()) {
	    document.getElementById('err-current').textContent = 'Obavezno polje.';
	    current.classList.add('invalid'); valid = false;
	}
	if (newPswd.value.length < 6) {
	    document.getElementById('err-new').textContent = 'Lozinka mora imati najmanje 6 karaktera.';
	    newPswd.classList.add('invalid'); valid = false;
	}
	if (newPswd.value !== confirm.value) {
	    document.getElementById('err-confirm').textContent = 'Lozinke se ne podudaraju.';
	    confirm.classList.add('invalid'); valid = false;
	}
	return valid;
}

</script>




<jsp:include page="./footer.jsp"/>