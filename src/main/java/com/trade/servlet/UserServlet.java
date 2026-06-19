package com.trade.servlet;

import com.trade.dao.UserDAO;
import com.trade.dao.impl.UserDAOImpl;
import com.trade.bean.User;
import com.trade.listener.OnlineSessionListener;
import com.trade.util.MD5Util;
import com.trade.util.UploadUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/user/*")
public class UserServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null) pathInfo = "/login";
        switch (pathInfo) {
            case "/login":
                login(req, resp);
                break;
            case "/register":
                register(req, resp);
                break;
            case "/logout":
                logout(req, resp);
                break;
            case "/update":
                updateInfo(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/index.jsp");
                break;
        }
    }

    // 登录逻辑
    private void login(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        User user = userDAO.selectByUsername(username);
        // 账号不存在 或 密码加密对比失败
        if (user == null || !user.getPassword().equals(MD5Util.getMD5(password))) {
            req.getSession().setAttribute("msg", "账号或密码错误");
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        // 账号封禁校验
        if (user.getStatus() == 0) {
            req.getSession().setAttribute("msg", "账号已被封禁，无法登录");
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        // 登录成功存入session
        HttpSession session = req.getSession();
        session.setAttribute("loginUser", user);
        resp.sendRedirect(req.getContextPath() + "/goods/list.jsp");
        // 登录成功，在线人数+1
        OnlineSessionListener.addOnline();
    }

    // 注册逻辑
    private void register(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String phone = req.getParameter("phone");
        String realName = req.getParameter("realName");
        String college = req.getParameter("college");
        String dorm = req.getParameter("dorm");

        // 账号查重
        if (userDAO.selectByUsername(username) != null) {
            req.getSession().setAttribute("msg", "该账号已被注册");
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(MD5Util.getMD5(password));
        newUser.setPhone(phone);
        newUser.setRealName(realName);
        newUser.setCollege(college);
        newUser.setDorm(dorm);
        newUser.setAvatar("upload/default.png");
        newUser.setCredit(100);
        newUser.setStatus(1);

        int rows = userDAO.insert(newUser);
        if (rows > 0) {
            req.getSession().setAttribute("msg", "注册成功，请登录");
        } else {
            req.getSession().setAttribute("msg", "注册失败，请重试");
        }
        resp.sendRedirect(req.getContextPath() + "/index.jsp");
    }

    // 退出登录
    private void logout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession();
        session.invalidate();
        resp.sendRedirect(req.getContextPath() + "/index.jsp");
        // 退出登录，在线人数-1
        OnlineSessionListener.removeOnline();
    }

    // 修改个人信息（含头像上传）
    private void updateInfo(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        HttpSession session = req.getSession();
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        String phone = req.getParameter("phone");
        String realName = req.getParameter("realName");
        String college = req.getParameter("college");
        String dorm = req.getParameter("dorm");
        String avatarPath = loginUser.getAvatar();

        // 判断是否上传头像
        if (req.getPart("avatar").getSubmittedFileName() != null && req.getPart("avatar").getSubmittedFileName().length() > 0) {
            avatarPath = UploadUtil.uploadImage(req, "avatar");
        }

        loginUser.setPhone(phone);
        loginUser.setRealName(realName);
        loginUser.setCollege(college);
        loginUser.setDorm(dorm);
        loginUser.setAvatar(avatarPath);

        userDAO.update(loginUser);
        session.setAttribute("loginUser", loginUser);
        resp.sendRedirect(req.getContextPath() + "/user/info.jsp");
    }
}