<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../WEB-INF/header.jsp" %>
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-lg-6">
            <div class="card shadow p-4">
                <h3 class="text-center mb-4">个人信息设置</h3>
                <div class="text-center mb-4">
                    <img src="${pageContext.request.contextPath}/${loginUser.avatar}" width="120" height="120" class="rounded-circle border"
                         onerror="this.src='${pageContext.request.contextPath}/assets/images/default.png'">
                </div>
                <form action="${pageContext.request.contextPath}/user/update" method="post" enctype="multipart/form-data">
                    <div class="mb-3">
                        <label class="form-label">更换头像</label>
                        <input type="file" class="form-control" name="avatar" accept="image/*">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">账号（不可修改）</label>
                        <input type="text" class="form-control" value="${loginUser.username}" disabled>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">姓名</label>
                        <input type="text" class="form-control" name="realName" value="${loginUser.realName}" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">手机号</label>
                        <input type="tel" class="form-control" name="phone" value="${loginUser.phone}" required>
                    </div>
                    <div class="mb-4">
                        <label class="form-label">学院宿舍</label>
                        <input type="text" class="form-control" name="college" value="${loginUser.college}" required>
                    </div>
                    <button class="btn btn-primary w-100"><i class="fa fa-save"></i> 保存修改</button>
                </form>
            </div>
        </div>
    </div>
</div>
<%@ include file="../WEB-INF/footer.jsp" %>