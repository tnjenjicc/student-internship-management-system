<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="bs">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${param.pageTitle}</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700&family=Sora:wght@600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/styles/main.css">
</head>
<body>
<nav class="navbar">
    <div class="navbar-brand">
        <span class="brand-text">Kompanija - Upravljanje praksama</span>
    </div>
    <div class="navbar-links">
        <a href="${pageContext.request.contextPath}/jsp//internships.jsp" class="${param.active eq 'internships' ? 'active' : ''}">Prakse</a>
        <a href="${pageContext.request.contextPath}/jsp/applications.jsp" class="${param.active eq 'applications' ? 'active' : ''}">Prijave</a>
        <a href="${pageContext.request.contextPath}/jsp/diary.jsp" class="${param.active eq 'diary' ? 'active' : ''}">Dnevnik rada</a>
        <a href="${pageContext.request.contextPath}/jsp/feedback.jsp" class="${param.active eq 'feedback' ? 'active' : ''}">Ocjenjivanje</a>
        <a href="${pageContext.request.contextPath}/jsp/password.jsp" class="${param.active eq 'password' ? 'active' : ''}">Lozinka</a>
    </div>
    <div class="navbar-user">
        <span class="username">${sessionScope.username}</span>
        <a href="${pageContext.request.contextPath}/logout" class="btn-logout">Odjavi se</a>
    </div>
</nav>
<main class="page-content">