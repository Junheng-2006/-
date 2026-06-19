package com.trade.servlet;

import com.trade.dao.GoodsDAO;
import com.trade.dao.impl.GoodsDAOImpl;
import com.trade.dao.DiscountStrategyDAO;
import com.trade.dao.impl.DiscountStrategyDAOImpl;
import com.trade.bean.Goods;
import com.trade.bean.DiscountStrategy;
import com.trade.bean.User;
import com.trade.strategy.PriceContext;
import com.trade.strategy.StrategyFactory;
import com.trade.util.UploadUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@WebServlet("/goods/*")
public class GoodsServlet extends HttpServlet {
    private GoodsDAO goodsDAO = new GoodsDAOImpl();
    private DiscountStrategyDAO discountStrategyDAO = new DiscountStrategyDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if(path == null) path = "/list";
        switch (path) {
            case "/add":
                addGoods(req, resp);
                break;
            case "/list":
                listGoods(req, resp);
                break;
            case "/my":
                myGoods(req, resp);
                break;
            case "/detail":
                goodsDetail(req, resp);
                break;
            case "/delete":
                deleteGoods(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/goods/list.jsp");
                break;
        }
    }

    // 发布商品
    private void addGoods(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User loginUser = (User) session.getAttribute("loginUser");

        Integer cid = Integer.parseInt(req.getParameter("cid"));
        String title = req.getParameter("title");
        String desc = req.getParameter("description");
        BigDecimal price = new BigDecimal(req.getParameter("price"));
        Integer oldLevel = Integer.parseInt(req.getParameter("oldLevel"));

        // 上传商品图片
        String imgUrl = UploadUtil.uploadImage(req, "imgFile");

        Goods goods = new Goods();
        goods.setUid(loginUser.getUid());
        goods.setCid(cid);
        goods.setTitle(title);
        goods.setDescription(desc);
        goods.setPrice(price);
        goods.setOldLevel(oldLevel);
        goods.setImgUrl(imgUrl);
        goods.setBrowseCount(0);
        goods.setLockStatus(0);
        goods.setStatus(1);
        goods.setCreateTime(new Date());

        goodsDAO.insert(goods);
        resp.sendRedirect(req.getContextPath() + "/goods/my");
    }

    // 全部商品列表，自动计算折扣价（策略模式）
    private void listGoods(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Goods> goodsList = goodsDAO.selectAll();
        List<DiscountStrategy> openStrategyList = discountStrategyDAO.selectOpenStrategy();
        PriceContext context = new PriceContext();

        // 给每个商品计算折后价存入request
        req.setAttribute("goodsList", goodsList);
        req.setAttribute("strategyList", openStrategyList);
        req.getRequestDispatcher("/goods/list.jsp").forward(req, resp);
        // 遍历商品，预计算8折价格存入临时属性
        for(Goods g : goodsList){
            BigDecimal discountPrice = g.getPrice().multiply(new BigDecimal("0.8"));
            req.setAttribute("disPrice_"+g.getGid(), discountPrice);
        }
    }

    // 我发布的商品
    private void myGoods(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User loginUser = (User) session.getAttribute("loginUser");
        List<Goods> myGoods = goodsDAO.selectByUid(loginUser.getUid());
        req.setAttribute("myGoods", myGoods);
        req.getRequestDispatcher("/goods/my.jsp").forward(req, resp);
    }

    // 商品详情页，计算折扣
    private void goodsDetail(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer gid = Integer.parseInt(req.getParameter("gid"));
        Goods goods = goodsDAO.selectById(gid);
        // 浏览量+1
        goods.setBrowseCount(goods.getBrowseCount() + 1);
        goodsDAO.update(goods);

        req.setAttribute("goods", goods);
        req.getRequestDispatcher("/goods/detail.jsp").forward(req, resp);
        // 商品详情方法内添加
        BigDecimal discountPrice = goods.getPrice().multiply(new BigDecimal("0.8"));
        req.setAttribute("detailDiscountPrice", discountPrice);
    }

    // 删除自己发布的商品
    private void deleteGoods(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer gid = Integer.parseInt(req.getParameter("gid"));
        HttpSession session = req.getSession();
        User loginUser = (User) session.getAttribute("loginUser");
        Goods goods = goodsDAO.selectById(gid);

        // 只能删除自己的商品
        if(goods != null && goods.getUid().equals(loginUser.getUid())){
            goodsDAO.deleteById(gid);
        }
        resp.sendRedirect(req.getContextPath() + "/goods/my");
    }
}