<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:if test="${job == null}"><c:redirect url="/recruiter/dashboard"/></c:if>
<c:set var="active" value="dashboard"/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Applicants - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="wrap">
<div class="page-head">
  <h1>Applicants: <c:out value="${job.title}"/></h1>
  <a class="btn ghost" href="${ctx}/recruiter/dashboard">Back to dashboard</a>
</div>
<c:choose>
  <c:when test="${empty applications}"><div class="card empty">No one has applied to this job yet.</div></c:when>
  <c:otherwise>
    <div class="card"><div class="table-wrap"><table>
      <tr><th>Candidate</th><th>Skills</th><th>Experience</th><th>Resume</th><th>Applied on</th><th>Status</th><th>Action</th></tr>
      <c:forEach var="a" items="${applications}">
        <tr>
          <td><b><c:out value="${a.candidateName}"/></b><br><span class="muted"><c:out value="${a.candidateEmail}"/></span></td>
          <td><c:out value="${empty a.skills ? '-' : a.skills}"/></td>
          <td><c:out value="${empty a.experience ? '-' : a.experience}"/></td>
          <td>
            <c:choose>
              <c:when test="${not empty a.resumePath}"><a href="${ctx}/resume?userId=${a.candidateId}" target="_blank" rel="noopener">View PDF</a></c:when>
              <c:otherwise><span class="muted">-</span></c:otherwise>
            </c:choose>
          </td>
          <td><fmt:formatDate value="${a.appliedOn}" pattern="dd MMM yyyy"/></td>
          <td><span class="badge st-${fn:toLowerCase(a.status)}"><c:out value="${a.status}"/></span></td>
          <td class="row-actions">
            <form class="inline" action="${ctx}/status" method="post">
              <input type="hidden" name="appId" value="${a.id}">
              <input type="hidden" name="jobId" value="${job.id}">
              <button class="btn-sm" name="status" value="SHORTLISTED" type="submit" ${a.status == 'SHORTLISTED' ? 'disabled' : ''}>Shortlist</button>
              <button class="btn-sm danger" name="status" value="REJECTED" type="submit" ${a.status == 'REJECTED' ? 'disabled' : ''}>Reject</button>
            </form>
          </td>
        </tr>
      </c:forEach>
    </table></div></div>
  </c:otherwise>
</c:choose>
</main>
<%@ include file="/common/footer.jsp" %>
</body>
</html>
