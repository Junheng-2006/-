<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.trade.bean.GoodsCategory" %>  <!-- 根据你的实际包路径调整 -->
<%@ include file="../WEB-INF/header.jsp" %>

<%
    // 从 request 中获取分类列表
    List<GoodsCategory> categoryList = (List<GoodsCategory>) request.getAttribute("categoryList");
    if (categoryList == null) {
        categoryList = new java.util.ArrayList<>();
    }
%>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3><i class="fa fa-tags text-warning"></i> 商品分类管理</h3>
        <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#addModal">新增分类</button>
    </div>
    <div class="card shadow">
        <div class="table-responsive">
            <table class="table table-hover mb-0">
                <thead class="table-dark">
                <tr>
                    <th>分类ID</th>
                    <th>分类名称</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <%
                    if (categoryList.isEmpty()) {
                %>
                <tr>
                    <td colspan="3" class="text-center text-muted">暂无分类数据</td>
                </tr>
                <%
                } else {
                    for (GoodsCategory cat : categoryList) {
                %>
                <tr>
                    <td><%= cat.getCid() %></td>
                    <td><%= cat.getCname() %></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/admin/delCategory?cid=<%= cat.getCid() %>" class="btn btn-sm btn-danger" onclick="return confirm('确认删除？')">删除</a>
                    </td>
                </tr>
                <%
                        }
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<!-- 新增分类弹窗 -->
<div class="modal fade" id="addModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5>新增商品分类</h5>
                <button class="btn-close" data-bs-dismiss="modal"></button>
            </div>
            <form action="${pageContext.request.contextPath}/admin/addCategory" method="post">
                <div class="modal-body">
                    <label class="form-label">分类名称</label>
                    <input type="text" class="form-control" name="cname" required>
                </div>
                <div class="modal-footer">
                    <button class="btn btn-secondary" data-bs-dismiss="modal">取消</button>
                    <button class="btn btn-primary">添加</button>
                </div>
            </form>
        </div>
    </div>
</div>

<%@ include file="../WEB-INF/footer.jsp" %>