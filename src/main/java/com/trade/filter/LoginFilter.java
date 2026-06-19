package com.trade.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * 登录拦截过滤器：未登录用户拦截跳转登录页
 */
@WebFilter("/*")
public class LoginFilter implements Filter {
    // 放行地址：登录、注册、首页、静态资源
    private static final List<String> ALLOW_URL = Arrays.asList(
            "/user/login",
            "/user/register",
            "/index.jsp",
            "/assets/",
            "/upload/"
    );

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String url = req.getServletPath();

        // 判断是否是放行地址
        boolean isAllow = false;
        for (String allow : ALLOW_URL) {
            if (url.startsWith(allow)) {
                isAllow = true;
                break;
            }
        }
        if (isAllow) {
            chain.doFilter(request, response);
            return;
        }

        // 校验session登录用户
        HttpSession session = req.getSession();
        Object loginUser = session.getAttribute("loginUser");
        if (loginUser == null) {
            // 未登录，跳转到登录页面
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        // 已登录，放行
        chain.doFilter(request, response);
    }
}