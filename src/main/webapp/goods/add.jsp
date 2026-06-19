<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../WEB-INF/header.jsp" %>
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-lg-7">
            <div class="card shadow p-4">
                <h3 class="text-center mb-4"><i class="fa fa-plus-circle text-primary"></i> 发布闲置商品</h3>
                <form action="${pageContext.request.contextPath}/goods/add" method="post" enctype="multipart/form-data">
                    <div class="mb-3">
                        <label class="form-label">商品标题</label>
                        <input type="text" class="form-control" name="title" required placeholder="简短清晰描述商品">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">商品分类ID</label>
                        <input type="number" class="form-control" name="cid" required placeholder="后台分类管理查看分类编号">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">原价（元）</label>
                        <input type="number" step="0.01" min="0.01" class="form-control" name="price" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">新旧成色（1-10成新）</label>
                        <input type="number" min="1" max="10" class="form-control" name="oldLevel" value="8" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">商品图片</label>
                        <input type="file" class="form-control" name="imgFile" accept="image/*" required>
                        <div class="form-text">支持jpg/png，图片清晰展示商品细节</div>
                    </div>
                    <div class="mb-4">
                        <label class="form-label">商品详细描述</label>
                        <textarea class="form-control" rows="4" name="description" required placeholder="描述成色、使用时长、有无瑕疵等"></textarea>
                    </div>
                    <button class="btn btn-primary w-100"><i class="fa fa-paper-plane"></i> 发布商品</button>
                </form>
            </div>
        </div>
    </div>
</div>
<%@ include file="../WEB-INF/footer.jsp" %>