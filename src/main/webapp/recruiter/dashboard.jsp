<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:if test="${jobs == null}"><c:redirect url="/recruiter/dashboard"/></c:if>
<c:set var="active" value="dashboard"/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Recruiter Dashboard - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="wrap">
<div class="page-head"><h1>Recruiter dashboard</h1><a class="btn" href="${ctx}/jobpost">Post new job</a></div>
<div class="stats">
  <div class="card stat"><b>${activeJobs}</b><span>Active jobs</span></div>
  <div class="card stat"><b>${totalApplicants}</b><span>Total applicants</span></div>
  <div class="card stat"><b>${shortlisted}</b><span>Shortlisted</span></div>
</div>
<div class="card">
  <div class="card-head"><h2>My jobs</h2></div>
  <c:choose>
    <c:when test="${empty jobs}"><p class="muted">You have not posted any job yet. <a href="${ctx}/jobpost">Post your first job</a></p></c:when>
    <c:otherwise>
      <div class="table-wrap"><table>
        <tr><th>Job</th><th>Location</th><th>Posted</th><th>Applicants</th><th>Actions</th></tr>
        <c:forEach var="j" items="${jobs}">
          <tr>
            <td><b><c:out value="${j.title}"/></b></td>
            <td><c:out value="${j.location}"/></td>
            <td><fmt:formatDate value="${j.postedOn}" pattern="dd MMM yyyy"/></td>
            <td>${j.applicantCount}</td>
            <td class="row-actions">
              <a class="btn-sm" href="${ctx}/applicants?jobId=${j.id}">Applicants</a>
              <a class="btn-sm" href="${ctx}/jobpost?id=${j.id}">Edit</a>
              <form class="inline" action="${ctx}/jobpost" method="post" data-confirm="Delete this job and all its applications?">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="${j.id}">
                <button class="btn-sm danger" type="submit">Delete</button>
              </form>
            </td>
          </tr>
        </c:forEach>
      </table></div>
    </c:otherwise>
  </c:choose>
</div>
</main>
<%@ include file="/common/footer.jsp" %>
</body>
</html>
