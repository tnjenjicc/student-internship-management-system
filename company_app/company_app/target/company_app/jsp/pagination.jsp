<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:if test="${totalPages > 1}">
<div class="pagination">
	<c:if test="${page > 1}">
        <a href="?${param.baseQuery}&page=${page - 1}" class="page-btn">&#8249;</a>
    </c:if>
    <c:forEach var="i" begin="1" end="${totalPages}">
        <a href="?${param.baseQuery}&page=${i}"
           class="page-btn ${i eq page ? 'active' : ''}">${i}</a>
    </c:forEach>
    <c:if test="${page < totalPages}">
        <a href="?${param.baseQuery}&page=${page + 1}" class="page-btn">&#8250;</a>
    </c:if>
	
</div>

</c:if>