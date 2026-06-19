package com.trade.servlet;

import com.trade.dao.GoodsCategoryDAO;
import com.trade.dao.UserDAO;
import com.trade.dao.impl.GoodsCategoryDAOImpl;
import com.trade.dao.impl.UserDAOImpl;
import com.trade.bean.GoodsCategory;
import com.trade.bean.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/*")
public class AdminServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAOImpl();
    private GoodsCategoryDAO categoryDAO = new GoodsCategoryDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if(path == null) path = "/userList";
        switch (path) {
            case "/userList":
                userList(req, resp);
                break;
            case "/banUser":
                banUser(req, resp);
                break;
            case "/categoryList":
                categoryList(req, resp);
                break;
            case "/addCategory":
                addCategory(req, resp);
                break;
            case "/delCategory":
                delCategory(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/admin/userList.jsp");
                break;
        }
    }

    // 全部用户列表
    private void userList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<User> userList = userDAO.selectAll();
        req.setAttribute("userList", userList);
        req.getRequestDispatcher("/admin/userList.jsp").forward(req, resp);
    }

    // 封禁/解封用户
    private void banUser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer uid = Integer.parseInt(req.getParameter("uid"));
        User user = userDAO.selectById(uid);
        // 1正常 0封禁
        user.setStatus(user.getStatus() == 1 ? 0 : 1);
        userDAO.update(user);
        resp.sendRedirect(req.getContextPath() + "/admin/userList");
    }

    // 分类列表
    private void categoryList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<GoodsCategory> categoryList = categoryDAO.selectAll();
        req.setAttribute("categoryList", categoryList);
        req.getRequestDispatcher("/admin/categoryList.jsp").forward(req, resp);
    }

    // 新增商品分类
    private void addCategory(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String cname = req.getParameter("cname");
        GoodsCategory category = new GoodsCategory();
        category.setCname(cname);
        categoryDAO.insert(category);
        resp.sendRedirect(req.getContextPath() + "/admin/categoryList");
    }

    // 删除分类
    private void delCategory(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer cid = Integer.parseInt(req.getParameter("cid"));
        categoryDAO.deleteById(cid);
        resp.sendRedirect(req.getContextPath() + "/admin/categoryList");
    }
}