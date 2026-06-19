<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="WEB-INF/header.jsp" %>

<style>
    .banner{height:360px;object-fit:cover;width:100%;border-radius:8px;}
    .card-shadow{box-shadow:0 4px 16px rgba(0,0,0,0.1);border:none;border-radius:12px;}
    .tab-login .nav-link.active{background:#0d6efd;color:#fff;border-radius:8px;}
    .msg-tip{position:fixed;top:20px;right:20px;z-index:9999;}
</style>

<div class="container mt-4">
    <!-- 轮播横幅 -->
    <div id="bannerCarousel" class="carousel slide mb-5 card-shadow" data-bs-ride="carousel">
        <div class="carousel-inner rounded">
            <div class="carousel-item active">
                <img src="${pageContext.request.contextPath}/assets/images/banner1.jpg" class="banner d-block w-100" alt="banner1">
            </div>
            <div class="carousel-item">
                <img src="${pageContext.request.contextPath}/assets/images/banner2.jpg" class="banner d-block w-100" alt="banner2">
            </div>
            <div class="carousel-item">
                <img src="${pageContext.request.contextPath}/assets/images/banner3.jpg" class="banner d-block w-100" alt="banner3">
            </div>
        </div>
        <button class="carousel-control-prev" type="button" data-bs-target="#bannerCarousel" data-bs-slide="prev">
            <span class="carousel-control-prev-icon"></span>
        </button>
        <button class="carousel-control-next" type="button" data-bs-target="#bannerCarousel" data-bs-slide="next">
            <span class="carousel-control-next-icon"></span>
        </button>
    </div>

    <!-- 登录注册卡片 -->
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-4">
            <div class="card card-shadow p-4">
                <ul class="nav nav-pills tab-login mb-4 justify-content-center gap-2">
                    <li class="nav-item">
                        <button class="nav-link active w-100" data-bs-toggle="tab" data-bs-target="#loginTab">账号登录</button>
                    </li>
                    <li class="nav-item">
                        <button class="nav-link w-100" data-bs-toggle="tab" data-bs-target="#regTab">新用户注册</button>
                    </li>
                </ul>
                <div class="tab-content">
                    <!-- 登录表单 -->
                    <div class="tab-pane fade show active" id="loginTab">
                        <form action="${pageContext.request.contextPath}/user/login" method="post">
                            <div class="mb-3">
                                <label class="form-label"><i class="fa fa-user"></i> 账号</label>
                                <input type="text" class="form-control" name="username" required placeholder="请输入账号">
                            </div>
                            <div class="mb-3">
                                <label class="form-label"><i class="fa fa-lock"></i> 密码</label>
                                <input type="password" class="form-control" name="password" required placeholder="请输入密码">
                            </div>
                            <button class="btn btn-primary w-100 mt-2"><i class="fa fa-sign-in"></i> 立即登录</button>
                        </form>
                    </div>
                    <!-- 注册表单 -->
                    <div class="tab-pane fade" id="regTab">
                        <form action="${pageContext.request.contextPath}/user/register" method="post">
                            <div class="mb-3">
                                <label class="form-label">账号</label>
                                <input type="text" class="form-control" name="username" required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">密码</label>
                                <input type="password" class="form-control" name="password" required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">姓名</label>
                                <input type="text" class="form-control" name="realName" required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">手机号</label>
                                <input type="tel" class="form-control" name="phone" required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">学院宿舍</label>
                                <input type="text" class="form-control" name="college" required placeholder="如：计算机学院3栋201">
                            </div>
                            <button class="btn btn-success w-100 mt-2"><i class="fa fa-user-plus"></i> 注册账号</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="WEB-INF/footer.jsp" %>