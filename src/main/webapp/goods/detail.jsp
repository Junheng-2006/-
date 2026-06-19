<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../WEB-INF/header.jsp" %>
<style>
    .detail-img{
        width:100%;
        border-radius:12px;
        box-shadow:0 2px 12px rgba(0,0,0,0.1);
    }
    .modal-dialog{
        max-width:500px;
    }
    .info-block{
        background:#f8f9fa;
        border-radius:10px;
        padding:16px;
    }
</style>
<div class="container mt-5">
    <div class="row g-5">
        <!-- 左侧大图 -->
        <div class="col-md-6">
            <img class="detail-img"
                 src="${pageContext.request.contextPath}/${goods.imgUrl}"
                 onerror="this.src='${pageContext.request.contextPath}/assets/images/goods-default.jpg'">
        </div>
        <!-- 右侧商品信息 -->
        <div class="col-md-6">
            <h2>${goods.title}</h2>
            <div class="mt-3 info-block">
                <div class="d-flex justify-content-between mb-2">
                    <span>原价</span>
                    <span class="text-decoration-line-through">¥${goods.price}</span>
                </div>
                <div class="d-flex justify-content-between mb-2">
                    <span>折后价</span>
                    <span class="text-danger fw-bold fs-4">¥${detailDiscountPrice}</span>
                </div>
                <div class="d-flex justify-content-between mb-2">
                    <span>成色</span>
                    <span>${goods.oldLevel}成新</span>
                </div>
                <div class="d-flex justify-content-between mb-2">
                    <span>浏览量</span>
                    <span>${goods.browseCount}次</span>
                </div>
                <div class="d-flex justify-content-between">
                    <span>商品状态</span>
                    <c:if test="${goods.lockStatus == 1}">
                        <span class="text-warning"><i class="fa fa-lock"></i> 已锁定议价</span>
                    </c:if>
                    <c:if test="${goods.lockStatus == 0}">
                        <span class="text-success">正常可议价</span>
                    </c:if>
                </div>
            </div>

            <div class="mt-4">
                <h5>商品描述</h5>
                <p class="text-secondary">${goods.description}</p>
            </div>

            <div class="mt-4 d-flex gap-3">
                <c:if test="${loginUser.uid != goods.uid}">
                    <!-- 打开聊天会话 -->
                    <a href="${pageContext.request.contextPath}/chat/openSession?gid=${goods.gid}" class="btn btn-primary flex-grow-1">
                        <i class="fa fa-comments"></i> 联系卖家聊天
                    </a>
                    <!-- 议价弹窗按钮 -->
                    <button class="btn btn-danger flex-grow-1" data-bs-toggle="modal" data-bs-target="#bargainModal">
                        <i class="fa fa-handshake-o"></i> 发起议价
                    </button>
                </c:if>
                <c:if test="${loginUser.uid == goods.uid}">
                    <span class="text-secondary">这是你发布的商品，无法议价</span>
                </c:if>
            </div>
        </div>
    </div>
</div>

<!-- 议价弹窗 -->
<div class="modal fade" id="bargainModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">发起议价</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
            </div>
            <form action="${pageContext.request.contextPath}/chat/bargain" method="post">
                <div class="modal-body">
                    <input type="hidden" name="gid" value="${goods.gid}">
                    <input type="hidden" name="sid" value="${param.sid}">
                    <label class="form-label">你的出价</label>
                    <input type="number" step="0.01" min="0.01" class="form-control" name="offerPrice" required placeholder="低于原价合理出价">
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
                    <button type="submit" class="btn btn-danger">提交议价</button>
                </div>
            </form>
        </div>
    </div>
</div>
<%@ include file="../WEB-INF/footer.jsp" %>