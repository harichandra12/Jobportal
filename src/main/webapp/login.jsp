<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:set var="active" value="login"/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Login - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="auth">
<div class="card auth-card">
  <h1>Sign in</h1>
  <p class="sub">Welcome back. Log in to continue.</p>
  <c:if test="${not empty error}"><p class="msg error"><c:out value="${error}"/></p></c:if>
  <c:if test="${param.registered == '1'}"><p class="msg ok">Account created. Please log in.</p></c:if>
  <form action="${ctx}/login" method="post">
    <label for="email">Email</label>
    <input id="email" type="email" name="email" value="<c:out value='${param.email}'/>" required autofocus>
    <label for="password">Password</label>
    <input id="password" type="password" name="password" required>
    <button class="btn block" type="submit">Login</button>
  </form>
  <p class="alt">New here? <a href="${ctx}/register.jsp">Create an account</a></p>
</div>
</main>
<%@ include file="/common/footer.jsp" %>
</body>
</html>
