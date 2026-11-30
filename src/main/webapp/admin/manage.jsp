<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:if test="${users == null}"><c:redirect url="/admin/users"/></c:if>
<c:set var="active" value="manage"/>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Manage - JobPortal</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="/common/header.jsp" %>
<main class="wrap">
<div class="page-head"><h1>Manage users and jobs</h1></div>
<div class="card">
  <div class="card-head"><h2>All users</h2></div>
  <div class="table-wrap"><table>
    <tr><th>ID</th><th>Name</th><th>Email</th><th>Role</th><th>Status</th><th>Actions</th></tr>
    <c:forEach var="u" items="${users}">
          <tr>
            <td>${u.id}</td>
            <td><b><c:out value="${u.name}"/></b></td>
            <td><c:out value="${u.email}"/></td>
            <td><c:out value="${fn:toLowerCase(u.role)}"/></td>
            <td><span class="badge st-${fn:toLowerCase(u.status)}"><c:out value="${u.status}"/></span></td>
            <td class="row-actions">
<c:if test="${u.role != 'ADMIN'}">
  <form class="inline" action="${ctx}/admin/users" method="post">
    <input type="hidden" name="id" value="${u.id}">
    <c:choose>
      <c:when test="${u.status == 'ACTIVE'}"><button class="btn-sm" name="action" value="block" type="submit">Block</button></c:when>
      <c:otherwise><button class="btn-sm" name="action" value="unblock" type="submit">Unblock</button></c:otherwise>
    </c:choose>
  </form>
  <form class="inline" action="${ctx}/admin/users" method="post" data-confirm="Delete this user and all their data?">
    <input type="hidden" name="id" value="${u.id}">
    <button class="btn-sm danger" name="action" value="deleteUser" type="submit">Delete</button>
  </form>
</c:if>
<c:if test="${u.role == 'ADMIN'}"><span class="muted">-</span></c:if>
</td>
          </tr>
    </c:forEach>
  </table></div>
</div>
<div class="card">
  <div class="card-head"><h2>All jobs</h2></div>
  <c:choose>
    <c:when test="${empty jobs}"><p class="muted">No jobs posted yet.</p></c:when>
    <c:otherwise>
      <div class="table-wrap"><table>
        <tr><th>Job</th><th>Company</th><th>Location</th><th>Posted</th><th>Applicants</th><th>Action</th></tr>
        <c:forEach var="j" items="${jobs}">
          <tr>
            <td><b><c:out value="${j.title}"/></b></td>
            <td><c:out value="${j.company}"/></td>
            <td><c:out value="${j.location}"/></td>
            <td><fmt:formatDate value="${j.postedOn}" pattern="dd MMM yyyy"/></td>
            <td>${j.applicantCount}</td>
            <td>
              <form class="inline" action="${ctx}/admin/users" method="post" data-confirm="Remove this job and its applications?">
                <input type="hidden" name="id" value="${j.id}">
                <button class="btn-sm danger" name="action" value="deleteJob" type="submit">Remove</button>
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
