<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:set var="active" value="register"/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Register - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="auth">
<div class="card auth-card">
  <h1>Create account</h1>
  <p class="sub">Join as a candidate to apply, or as a recruiter to hire.</p>
  <c:if test="${not empty error}"><p class="msg error"><c:out value="${error}"/></p></c:if>
  <form action="${ctx}/register" method="post">
    <label for="name">Name</label>
    <input id="name" type="text" name="name" value="<c:out value='${param.name}'/>" required autofocus>
    <label for="email">Email</label>
    <input id="email" type="email" name="email" value="<c:out value='${param.email}'/>" required>
    <label for="password">Password (min 6 characters)</label>
    <input id="password" type="password" name="password" minlength="6" required>
    <label for="role">I am a</label>
    <select id="role" name="role">
      <option value="CANDIDATE" ${param.role == 'CANDIDATE' ? 'selected' : ''}>Candidate (looking for jobs)</option>
      <option value="RECRUITER" ${param.role == 'RECRUITER' ? 'selected' : ''}>Recruiter (posting jobs)</option>
    </select>
    <button class="btn block" type="submit">Register</button>
  </form>
  <p class="alt">Already registered? <a href="${ctx}/login.jsp">Login</a></p>
</div>
</main>
<%@ include file="/common/footer.jsp" %>
</body>
</html>
