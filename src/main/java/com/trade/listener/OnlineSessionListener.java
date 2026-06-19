package com.trade.listener;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 在线人数统计监听器
 * 监听Session创建与销毁，统计当前在线登录用户数量
 */
@WebListener
public class OnlineSessionListener implements HttpSessionListener {
    // 原子计数器，保证线程安全统计在线人数
    public static final AtomicInteger onlineCount = new AtomicInteger(0);

    // 用户登录成功时手动调用+1，session创建不代表登录
    public static void addOnline() {
        onlineCount.incrementAndGet();
    }

    // session销毁/退出登录时-1
    public static void removeOnline() {
        onlineCount.decrementAndGet();
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        // 仅创建session不计数，等待登录成功再统计
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        // 存在登录用户说明是正常登录用户下线
        if (session.getAttribute("loginUser") != null) {
            removeOnline();
        }
    }
}