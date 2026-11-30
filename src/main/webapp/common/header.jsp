
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<header class="nav">

    <!-- Brand -->
    <a class="brand" href="${ctx}/">JobPortal</a>

    <!-- Navigation for logged-in users -->
    <c:if test="${not empty sessionScope.user}">

        <nav>

            <!-- Common Jobs link -->
            <a class="${active == 'jobs' ? 'on' : ''}"
               href="${ctx}/jobs">Jobs</a>

            <!-- Candidate Navigation -->
            <c:if test="${sessionScope.user.role == 'CANDIDATE'}">

                <a class="${active == 'dashboard' ? 'on' : ''}"
                   href="${ctx}/candidate/dashboard">Dashboard</a>

                <a class="${active == 'apps' ? 'on' : ''}"
                   href="${ctx}/candidate/applications">My Applications</a>

                <a class="${active == 'profile' ? 'on' : ''}"
                   href="${ctx}/candidate/profile">Profile</a>

            </c:if>

            <!-- Recruiter Navigation -->
            <c:if test="${sessionScope.user.role == 'RECRUITER'}">

                <a class="${active == 'dashboard' ? 'on' : ''}"
                   href="${ctx}/recruiter/dashboard">Dashboard</a>

                <a class="${active == 'postjob' ? 'on' : ''}"
                   href="${ctx}/jobpost">Post Job</a>

            </c:if>

            <!-- Admin Navigation -->
            <c:if test="${sessionScope.user.role == 'ADMIN'}">

                <a class="${active == 'dashboard' ? 'on' : ''}"
                   href="${ctx}/admin/dashboard">Dashboard</a>

                <a class="${active == 'manage' ? 'on' : ''}"
                   href="${ctx}/admin/users">Manage</a>

            </c:if>

        </nav>

        <!-- Logged-in User Details -->
        <div class="who">

            <span>
                <c:out value="${sessionScope.user.name}" />

                <small>
                    (<c:out value="${fn:toLowerCase(sessionScope.user.role)}" />)
                </small>
            </span>

            <a class="btn-out"
               href="${ctx}/logout">Logout</a>

        </div>

    </c:if>

</header>

<!-- Flash Message -->
<c:if test="${not empty sessionScope.flash}">

    <div class="flash">
        <c:out value="${sessionScope.flash}" />
    </div>

    <c:remove var="flash" scope="session" />

</c:if>
