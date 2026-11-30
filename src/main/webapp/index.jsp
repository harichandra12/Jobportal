<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<c:choose>
  <c:when test="${empty sessionScope.user}"><c:redirect url="/login.jsp"/></c:when>
  <c:when test="${sessionScope.user.role == 'ADMIN'}"><c:redirect url="/admin/dashboard"/></c:when>
  <c:when test="${sessionScope.user.role == 'RECRUITER'}"><c:redirect url="/recruiter/dashboard"/></c:when>
  <c:otherwise><c:redirect url="/candidate/dashboard"/></c:otherwise>
</c:choose>
