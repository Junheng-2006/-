<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../WEB-INF/header.jsp" %>
<style>
    .goods-card{
        border-radius:12px;
        box-shadow:0 2px 12px rgba(0,0,0,0.08);
        overflow:hidden;
        transition:0.3s;
        height:100%;
    }
    .goods-card:hover{
        transform:translateY(-6px);
        box-shadow:0 6px 20px rgba(0,0,0,0.12);
    }
    .goods-img{
        height:220px;
        object-fit:cover;
        width:100%;
    }
    .discount-tag{
        position:absolute;
        top:10px;
        left:10px;
        background:#dc3545;
        color:#fff;
        padding:3px 8px;
        border-radius:4px;
        font-size:13px;
    }
    .lock-tag{
        position:absolute;
        top:10px;
        right:10px;
        background:#ffc107;
        color:#000;
        padding:3px 8px;
        border-radius:4px;
        font-size:13px;
    }
    .price-original{
        text-decoration:line-through;
        color:#999;
        font-size:14px;
    }
    .price-now{
        color:#dc3545;
        font-weight:bold;
        font-size:20px;
    }
</style>
<div class="container mt-4">
    <div class="row mb-4 align-items-center">
        <div class="col-md-6">
            <h3><i class="fa fa-th-large text-primary"></i> 全部闲置商品</h3>
            <p class="text-secondary">海量校园二手好物，支持在线议价</p>
        </div>
        <div class="col-md-6 text-md-end">
            <c:if test="${not empty loginUser}">
                <a href="${pageContext.request.contextPath}/goods/add.jsp" class="btn btn-primary">
                    <i class="fa fa-plus-circle"></i> 发布我的商品
                </a>
            </c:if>
        </div>
    </div>

    <div class="row g-4">
        <c:forEach items="${goodsList}" var="goods">
            <div class="col-lg-3 col-md-4 col-sm-6">
                <div class="card goods-card position-relative">
                    <!-- 折扣标签 -->
                    <span class="discount-tag">限时折扣</span>
                    <!-- 锁定标识 -->
                    <c:if test="${goods.lockStatus == 1}">
                        <span class="lock-tag"><i class="fa fa-lock"></i> 已锁定议价</span>
                    </c:if>
                    <!-- 商品图片 -->
                    <img class="goods-img"
                         src="${pageContext.request.contextPath}/${goods.imgUrl}"
                         onerror="this.src='${pageContext.request.contextPath}/assets/images/goods-default.jpg'">
                    <div class="card-body">
                        <h5 class="card-title text-truncate">${goods.title}</h5>
                        <p class="text-secondary small mb-2">成色：${goods.oldLevel}成新 | 浏览${goods.browseCount}次</p>
                        <div class="d-flex gap-2 align-items-center">
                            <span class="price-original">¥${goods.price}</span>
                            <span class="price-now">¥${requestScope["disPrice_"+goods.gid]}</span>
                        </div>
                    </div>
                    <div class="card-footer bg-white border-top-0">
                        <a href="${pageContext.request.contextPath}/goods/detail?gid=${goods.gid}" class="btn btn-outline-primary w-100">
                            <i class="fa fa-eye"></i> 查看详情
                        </a>
                    </div>
                </div>
            </div>
        </c:forEach>
        <c:if test="${empty goodsList}">
            <div class="col-12 text-center py-5">
                <img src="${pageContext.request.contextPath}/assets/images/goods-default.jpg" width="120" class="opacity-50">
                <h4 class="text-secondary mt-3">暂无商品，快去发布第一件闲置吧</h4>
            </div>
        </c:if>
    </div>
</div>
<%@ include file="../WEB-INF/footer.jsp" %>