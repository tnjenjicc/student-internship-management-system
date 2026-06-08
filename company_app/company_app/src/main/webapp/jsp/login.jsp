<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<title>Prijava - Kompanija</title>
	<link rel="preconnect" href="https://fonts.googleapis.com">
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700&family=Sora:wght@600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/styles/main.css">
</head>
<body class="login-body">
	<div class="login-page">
		<div class="login-card">
			<div class="login-header">
				<h1>Prijava - Kompanija</h1>
				<p>Upravljanje studentskim praksama</p>
			</div>
			
			
			<c:if test="${not empty error}">
            	<div class="alert alert-error">${error}</div>
        	</c:if>

        	<form method="post" action="${pageContext.request.contextPath}/login" novalidate id="loginForm">
            	<div class="form-group">
                	<label for="username">Korisničko ime</label>
                	<input type="text" id="username" name="username"
                       placeholder="Unesite korisničko ime"
                       value="${param.username}"
                       required autocomplete="username">
                	<span class="field-error" id="err-username"></span>
            	</div>
            	
            	<div class="form-group">
                	<label for="password">Lozinka</label>
                	<input type="password" id="password" name="password"
                       placeholder="Unesite lozinku"
                       required autocomplete="current-password">
                	<span class="field-error" id="err-password"></span>
            	</div>
            	
            	<button type="submit" class="btn-login" id="submitBtn">Prijavi se</button>
        	</form>
		</div>
	</div>
	
	<script type="text/javascript">
		document.getElementById('loginForm').addEventListener('submit', function(e) {
	    	let valid = true;
	    	const u = document.getElementById('username');
	    	const p = document.getElementById('password');
	    
	    	document.getElementById('err-username').textContent = '';
	    	document.getElementById('err-password').textContent = '';
	    
	    	if (!u.value.trim()) {
	        	document.getElementById('err-username').textContent = 'Korisničko ime je obavezno.';
	        	valid = false;
	    	}
	    
	    	if (!p.value.trim()) {
	        	document.getElementById('err-password').textContent = 'Lozinka je obavezna.';
	        	valid = false;
	    	}
	    
	    	if (!valid) 
	    		e.preventDefault();
	    	else 
	    		document.getElementById('submitBtn').textContent = 'Prijava...';
		});
	</script>
</body>
</html>