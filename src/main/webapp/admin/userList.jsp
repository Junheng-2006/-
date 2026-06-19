<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../WEB-INF/header.jsp" %>
<div class="container mt-4">
    <h3 class="mb-4"><i class="fa fa-users text-warning"></i> 用户管理后台</h3>
    <div class="card shadow">
        <div class="table-responsive">
            <table class="table table-hover mb-0">
                <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>头像</th>
                    <th>账号</th>
                    <th>姓名</th>
                    <th>手机号</th>
                    <th>状态</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${userList}" var="u">
                    <tr>
                        <td>${u.uid}</td>
                        <td><img src="${pageContext.request.contextPath}/${u.avatar}" width="36" height="36" class="rounded-circle"
                                 onerror="this.src='${pageContext.request.contextPath}/assets/images/default.png'"></td>
                        <td>${u.username}</td>
                        <td>${u.realName}</td>
                        <td>${u.phone}</td>
                        <td>
                            <c:if test="${u.status == 1}"><span class="text-success">正常</span></c:if>
                            <c:if test="${u.status == 0}"><span class="text-danger">已封禁</span></c:if>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/admin/banUser?uid=${u.uid}" class="btn btn-sm btn-warning">
                                <c:if test="${u.status == 1}">封禁</c:if>
                                <c:if test="${u.status == 0}">解封</c:if>
                            </a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>
<%@ include file="../WEB-INF/footer.jsp" %>