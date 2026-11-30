<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:if test="${applications == null}"><c:redirect url="/candidate/applications"/></c:if>
<c:set var="active" value="apps"/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>My Applications - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="wrap">
<div class="page-head"><h1>My applications</h1></div>
<c:choose>
  <c:when test="${empty applications}">
    <div class="card empty">You have not applied to any job yet. <a href="${ctx}/jobs">Browse jobs</a></div>
  </c:when>
  <c:otherwise>
    <div class="card"><div class="table-wrap"><table>
      <tr><th>Job</th><th>Company</th><th>Applied on</th><th>Status</th><th></th></tr>
      <c:forEach var="a" items="${applications}">
        <tr>
          <td><b><c:out value="${a.jobTitle}"/></b></td>
          <td><c:out value="${a.company}"/></td>
          <td><fmt:formatDate value="${a.appliedOn}" pattern="dd MMM yyyy"/></td>
          <td><span class="badge st-${fn:toLowerCase(a.status)}"><c:out value="${a.status}"/></span></td>
          <td>
            <form class="inline" action="${ctx}/apply" method="post" data-confirm="Withdraw this application?">
              <input type="hidden" name="action" value="withdraw">
              <input type="hidden" name="appId" value="${a.id}">
              <button class="btn-sm danger" type="submit">Withdraw</button>
            </form>
          </td>
        </tr>
      </c:forEach>
    </table></div></div>
    <p class="muted">The status is updated by the recruiter and appears here automatically.</p>
  </c:otherwise>
</c:choose>
</main>
<%@ include file="/common/footer.jsp" %>
</body>
</html>
