package com.trade.websocket;

import com.trade.bean.User;
import javax.websocket.*;
import javax.websocket.server.ServerEndpoint;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * WebSocket实时聊天端点
 * 地址 ws://localhost:端口/项目名/chatWs
 */
@ServerEndpoint(value = "/chatWs", configurator = HttpSessionConfig.class)
public class ChatWebSocket {
    // 存储所有在线会话 <用户uid, 当前连接会话>
    private static final Map<Integer, Session> onlineUserMap = new ConcurrentHashMap<>();
    private Integer loginUid;

    /**
     * 客户端建立连接
     */
    @OnOpen
    public void onOpen(Session session, EndpointConfig config) {
        HttpSession httpSession = (HttpSession) config.getUserProperties().get("httpSession");
        User loginUser = (User) httpSession.getAttribute("loginUser");
        if (loginUser == null) {
            try {
                session.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return;
        }
        this.loginUid = loginUser.getUid();
        onlineUserMap.put(loginUid, session);
    }

    /**
     * 收到客户端消息，转发给对应聊天对方
     * 消息格式：sid|接收人uid|消息内容
     */
    @OnMessage
    public void onMessage(String message, Session session) {
        try {
            String[] arr = message.split("\\|");
            Integer targetUid = Integer.parseInt(arr[1]);
            String content = arr[2];
            // 组装推送消息
            String pushMsg = loginUid + "|" + content;
            Session targetSession = onlineUserMap.get(targetUid);
            if (targetSession != null && targetSession.isOpen()) {
                targetSession.getBasicRemote().sendText(pushMsg);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 连接关闭，移除在线用户
     */
    @OnClose
    public void onClose() {
        if (loginUid != null) {
            onlineUserMap.remove(loginUid);
        }
    }

    /**
     * 通信异常
     */
    @OnError
    public void onError(Session session, Throwable throwable) {
        throwable.printStackTrace();
    }
}