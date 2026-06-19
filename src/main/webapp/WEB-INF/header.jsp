<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!-- 引入 Bootstrap 和 Font Awesome -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<style>
    .nav-logo{height:45px;}
    .online-badge{background:#198754;color:#fff;padding:2px 8px;border-radius:12px;font-size:13px;}
</style>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">
    <div class="container">
        <a class="navbar-brand" href="#">
            <img src="${pageContext.request.contextPath}/assets/images/logo.png" class="nav-logo" alt="logo"> 校园二手交易平台
        </a>
        <div class="d-flex align-items-center gap-3">
            <span class="online-badge"><i class="fa fa-users"></i> 当前在线：0</span>
            <a href="#" class="btn btn-outline-light">登录/注册</a>
        </div>
    </div>
</nav>