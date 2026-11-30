<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:set var="active" value=""/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Error - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="auth">
<div class="card auth-card center">
  <c:choose>
    <c:when test="${pageContext.errorData.statusCode == 403}"><h1>Access denied</h1><p class="sub">Your role does not allow you to open this page.</p></c:when>
    <c:when test="${pageContext.errorData.statusCode == 404}"><h1>Page not found</h1><p class="sub">The page you are looking for does not exist.</p></c:when>
    <c:otherwise><h1>Something went wrong</h1><p class="sub">Please try again. If it keeps happening, contact the administrator.</p></c:otherwise>
  </c:choose>
  <a class="btn" href="${ctx}/">Go to home</a>
</div>
</main>
<%@ include file="/common/footer.jsp" %>
</body>
</html>
