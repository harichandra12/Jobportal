<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:if test="${applications == null}"><c:redirect url="/candidate/dashboard"/></c:if>
<c:set var="active" value="dashboard"/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Dashboard - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="wrap">
<div class="page-head"><h1>Welcome, <c:out value="${sessionScope.user.name}"/></h1></div>
<c:set var="pct" value="${(empty profile.skills ? 0 : 34) + (empty profile.experience ? 0 : 33) + (empty profile.resumePath ? 0 : 33)}"/>
<div class="stats">
  <div class="card stat"><b>${totalApplied}</b><span>Applications sent</span></div>
  <div class="card stat"><b>${shortlisted}</b><span>Shortlisted</span></div>
  <div class="card stat"><b>${rejected}</b><span>Rejected</span></div>
  <div class="card stat"><b>${pct}%</b><span>Profile complete</span></div>
</div>
<c:if test="${pct < 100}">
  <div class="card hint">Complete your profile and upload your resume so recruiters can review you. <a href="${ctx}/candidate/profile">Edit profile</a></div>
</c:if>
<div class="card">
  <div class="card-head"><h2>Recent applications</h2><a href="${ctx}/candidate/applications">View all</a></div>
  <c:choose>
    <c:when test="${empty applications}"><p class="muted">You have not applied to any job yet.</p></c:when>
    <c:otherwise>
      <div class="table-wrap"><table>
        <tr><th>Job</th><th>Company</th><th>Applied on</th><th>Status</th></tr>
        <c:forEach var="a" items="${applications}" end="4">
          <tr>
            <td><b><c:out value="${a.jobTitle}"/></b></td>
            <td><c:out value="${a.company}"/></td>
            <td><fmt:formatDate value="${a.appliedOn}" pattern="dd MMM yyyy"/></td>
            <td><span class="badge st-${fn:toLowerCase(a.status)}"><c:out value="${a.status}"/></span></td>
          </tr>
        </c:forEach>
      </table></div>
    </c:otherwise>
  </c:choose>
</div>
<div class="actions">
  <a class="btn" href="${ctx}/jobs">Find jobs</a>
  <a class="btn ghost" href="${ctx}/candidate/profile">Edit profile</a>
</div>
</main>
<%@ include file="/common/footer.jsp" %>
</body>
</html>
