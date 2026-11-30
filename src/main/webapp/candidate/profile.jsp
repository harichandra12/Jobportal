<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:if test="${profile == null}"><c:redirect url="/candidate/profile"/></c:if>
<c:set var="active" value="profile"/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Profile - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="wrap">
<div class="page-head"><h1>My profile</h1></div>
<div class="card form-card">
  <form action="${ctx}/candidate/profile" method="post" enctype="multipart/form-data">
    <label for="skills">Skills (comma separated)</label>
    <input id="skills" type="text" name="skills" placeholder="Java, JDBC, MySQL, HTML" value="<c:out value='${profile.skills}'/>">
    <label for="experience">Experience</label>
    <textarea id="experience" name="experience" rows="4" placeholder="Example: Fresher, or 2 years as a web developer"><c:out value="${profile.experience}"/></textarea>
    <label for="resume">Resume (PDF only, max 2 MB)</label>
    <input id="resume" type="file" name="resume" accept="application/pdf,.pdf">
    <p class="muted">
      <c:choose>
        <c:when test="${not empty profile.resumePath}">Current resume: <a href="${ctx}/resume?userId=${sessionScope.user.id}" target="_blank" rel="noopener">View resume</a>. Uploading a new file replaces it.</c:when>
        <c:otherwise>No resume uploaded yet.</c:otherwise>
      </c:choose>
    </p>
    <button class="btn" type="submit">Save profile</button>
  </form>
</div>
</main>
<%@ include file="/common/footer.jsp" %>
</body>
</html>
