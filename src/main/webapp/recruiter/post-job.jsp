<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:set var="active" value="postjob"/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Post Job - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="wrap">
<c:set var="editing" value="${job != null}"/>
<div class="page-head"><h1><c:out value="${editing ? 'Edit job' : 'Post a job'}"/></h1></div>
<div class="card form-card">
  <form action="${ctx}/jobpost" method="post">
    <input type="hidden" name="action" value="${editing ? 'update' : 'create'}">
    <c:if test="${editing}"><input type="hidden" name="id" value="${job.id}"></c:if>
    <c:if test="${company == null and not editing}">
      <label for="company">Company name</label>
      <input id="company" type="text" name="company" placeholder="Your company name" value="<c:out value='${sessionScope.user.name}'/>">
      <p class="muted">Set once. It is used for all your jobs.</p>
    </c:if>
    <label for="title">Job title *</label>
    <input id="title" type="text" name="title" value="<c:out value='${job.title}'/>" required>
    <div class="two">
      <div>
        <label for="jobType">Job type</label>
        <select id="jobType" name="jobType">
          <c:forEach var="t" items="${fn:split('Full-time,Part-time,Internship,Contract', ',')}">
            <option value="${t}" ${job.jobType == t ? 'selected' : ''}>${t}</option>
          </c:forEach>
        </select>
      </div>
      <div>
        <label for="salary">Salary</label>
        <input id="salary" type="text" name="salary" placeholder="6 LPA" value="<c:out value='${job.salary}'/>">
      </div>
    </div>
    <label for="location">Location</label>
    <input id="location" type="text" name="location" placeholder="Hyderabad" value="<c:out value='${job.location}'/>">
    <label for="skills">Required skills (comma separated)</label>
    <input id="skills" type="text" name="skills" placeholder="Java, JDBC, MySQL" value="<c:out value='${job.skills}'/>">
    <label for="description">Description</label>
    <textarea id="description" name="description" rows="5"><c:out value="${job.description}"/></textarea>
    <div class="actions">
      <button class="btn" type="submit"><c:out value="${editing ? 'Save changes' : 'Publish job'}"/></button>
      <a class="btn ghost" href="${ctx}/recruiter/dashboard">Cancel</a>
    </div>
  </form>
</div>
</main>
<%@ include file="/common/footer.jsp" %>
</body>
</html>
