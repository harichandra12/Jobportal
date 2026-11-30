<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:if test="${jobs == null}"><c:redirect url="/jobs"/></c:if>
<c:set var="active" value="jobs"/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Jobs - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="wrap">
<div class="page-head"><h1>Find jobs</h1></div>
<form class="card search" action="${ctx}/jobs" method="get">
  <input type="text" name="keyword" placeholder="Job title or skill" value="<c:out value='${param.keyword}'/>">
  <input type="text" name="location" placeholder="Location" value="<c:out value='${param.location}'/>">
  <button class="btn" type="submit">Search</button>
</form>
<p class="muted">${fn:length(jobs)} job(s) found</p>
<c:if test="${empty jobs}"><div class="card empty">No jobs found. Try a different keyword or location.</div></c:if>
<c:forEach var="j" items="${jobs}">
  <article class="card job">
    <div class="job-main">
      <h3><c:out value="${j.title}"/></h3>
      <p class="meta"><c:out value="${j.company}"/> &middot; <c:out value="${j.location}"/> &middot; <c:out value="${j.salary}"/> &middot; <fmt:formatDate value="${j.postedOn}" pattern="dd MMM yyyy"/></p>
      <c:if test="${not empty j.description}"><p class="desc"><c:out value="${fn:substring(j.description, 0, 180)}"/></p></c:if>
      <div class="tags">
        <c:if test="${not empty j.jobType}"><span class="tag type"><c:out value="${j.jobType}"/></span></c:if>
        <c:if test="${not empty j.skills}">
          <c:forEach var="s" items="${fn:split(j.skills, ',')}"><span class="tag"><c:out value="${fn:trim(s)}"/></span></c:forEach>
        </c:if>
      </div>
    </div>
    <div class="job-side">
      <c:if test="${sessionScope.user.role == 'CANDIDATE'}">
        <c:choose>
          <c:when test="${appliedIds.contains(j.id)}"><span class="badge st-applied">Applied</span></c:when>
          <c:otherwise>
            <form action="${ctx}/apply" method="post">
              <input type="hidden" name="jobId" value="${j.id}">
              <button class="btn" type="submit">Apply</button>
            </form>
          </c:otherwise>
        </c:choose>
      </c:if>
    </div>
  </article>
</c:forEach>
</main>
<%@ include file="/common/footer.jsp" %>
</body>
</html>
