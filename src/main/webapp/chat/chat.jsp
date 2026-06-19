<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../WEB-INF/header.jsp" %>
<style>
    .chat-box{
        height:500px;
        overflow-y:auto;
        background:#f8f9fa;
        border-radius:10px;
        padding:16px;
    }
    .msg-self{
        text-align:right;
        margin:8px 0;
    }
    .msg-self .msg-content{
        background:#0d6efd;
        color:#fff;
        border-radius:12px 12px 0 12px;
        display:inline-block;
        padding:8px 14px;
        max-width:70%;
    }
    .msg-other{
        text-align:left;
        margin:8px 0;
    }
    .msg-other .msg-content{
        background:#fff;
        border:1px solid #eee;
        border-radius:12px 12px 12px 0;
        display:inline-block;
        padding:8px 14px;
        max-width:70%;
    }
    .msg-img{
        max-width:180px;
        border-radius:6px;
    }
</style>
<div class="container mt-4">
    <h3 class="mb-4"><i class="fa fa-comments text-primary"></i> 在线聊天窗口</h3>
    <div class="chat-box" id="msgBox">
        <c:forEach items="${msgList}" var="msg">
            <c:if test="${msg.sendUid == loginUser.uid}">
                <div class="msg-self">
                    <div class="msg-content">
                        <c:if test="${msg.msgType == 1}">${msg.content}</c:if>
                        <c:if test="${msg.msgType == 3}">
                            <img src="${pageContext.request.contextPath}/${msg.msgImg}" class="msg-img">
                        </c:if>
                    </div>
                </div>
            </c:if>
            <c:if test="${msg.sendUid != loginUser.uid}">
                <div class="msg-other">
                    <div class="msg-content">
                        <c:if test="${msg.msgType == 1}">${msg.content}</c:if>
                        <c:if test="${msg.msgType == 3}">
                            <img src="${pageContext.request.contextPath}/${msg.msgImg}" class="msg-img">
                        </c:if>
                    </div>
                </div>
            </c:if>
        </c:forEach>
    </div>
    <!-- 发消息表单 -->
    <form action="${pageContext.request.contextPath}/chat/sendMsg" method="post" enctype="multipart/form-data" class="mt-3 d-flex gap-2">
        <input type="hidden" name="sid" value="${param.sid}">
        <input type="text" class="form-control flex-grow-1" name="content" placeholder="输入文字消息">
        <input type="file" class="form-control w-auto" name="msgImg" accept="image/*">
        <button class="btn btn-primary"><i class="fa fa-paper-plane"></i> 发送</button>
    </form>
</div>

<!-- WebSocket实时推送脚本 -->
<script>
    const wsUrl = "ws://" + window.location.host + "${pageContext.request.contextPath}/chatWs";
    let ws = new WebSocket(wsUrl);
    const msgBox = document.getElementById("msgBox");

    ws.onmessage = function(res){
        let arr = res.data.split("|");
        let sendUid = arr[0];
        let text = arr[1];
        let html = `<div class="msg-other"><div class="msg-content">${text}</div></div>`;
        msgBox.innerHTML += html;
        msgBox.scrollTop = msgBox.scrollHeight;
    }
    ws.onclose = ()=>console.log("聊天连接断开");
</script>
<%@ include file="../WEB-INF/footer.jsp" %>