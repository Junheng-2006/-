<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../WEB-INF/header.jsp" %>
<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3><i class="fa fa-list-alt text-primary"></i> 我发布的闲置商品</h3>
        <a href="${pageContext.request.contextPath}/goods/add.jsp" class="btn btn-primary">发布新商品</a>
    </div>
    <div class="row g-4">
        <c:forEach items="${myGoods}" var="g">
            <div class="col-lg-3 col-md-4 col-sm-6">
                <div class="card h-100">
                    <img src="${pageContext.request.contextPath}/${g.imgUrl}" height="180" style="object-fit:cover;"
                         onerror="this.src='${pageContext.request.contextPath}/assets/images/goods-default.jpg'">
                    <div class="card-body">
                        <h6 class="text-truncate">${g.title}</h6>
                        <p class="text-danger fw-bold">¥${g.price}</p>
                        <p class="small text-secondary">浏览：${g.browseCount}</p>
                    </div>
                    <div class="card-footer d-flex gap-2">
                        <a href="${pageContext.request.contextPath}/goods/detail?gid=${g.gid}" class="btn btn-sm btn-outline-primary flex-grow-1">查看</a>
                        <a href="${pageContext.request.contextPath}/goods/delete?gid=${g.gid}" class="btn btn-sm btn-danger flex-grow-1" onclick="return confirm('确认删除？')">删除</a>
                    </div>
                </div>
            </div>
        </c:forEach>
        <c:if test="${empty myGoods}">
            <div class="col-12 text-center py-5">
                <h4 class="text-secondary">你还没有发布任何商品</h4>
                <a href="${pageContext.request.contextPath}/goods/add.jsp" class="btn btn-primary mt-3">立即发布</a>
            </div>
        </c:if>
    </div>
</div>
<%@ include file="../WEB-INF/footer.jsp" %>