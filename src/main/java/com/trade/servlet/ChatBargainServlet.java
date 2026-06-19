package com.trade.servlet;

import com.trade.dao.BargainRecordDAO;
import com.trade.dao.ChatMsgDAO;
import com.trade.dao.ChatSessionDAO;
import com.trade.dao.GoodsDAO;
import com.trade.dao.impl.BargainRecordDAOImpl;
import com.trade.dao.impl.ChatMsgDAOImpl;
import com.trade.dao.impl.ChatSessionDAOImpl;
import com.trade.dao.impl.GoodsDAOImpl;
import com.trade.bean.BargainRecord;
import com.trade.bean.ChatMsg;
import com.trade.bean.ChatSession;
import com.trade.bean.Goods;
import com.trade.bean.User;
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

@WebServlet("/chat/*")
public class ChatBargainServlet extends HttpServlet {
    private ChatSessionDAO sessionDAO = new ChatSessionDAOImpl();
    private ChatMsgDAO msgDAO = new ChatMsgDAOImpl();
    private GoodsDAO goodsDAO = new GoodsDAOImpl();
    private BargainRecordDAO bargainDAO = new BargainRecordDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if(path == null) path = "/session";
        switch (path) {
            case "/openSession":
                openChatSession(req, resp);
                break;
            case "/sendMsg":
                sendChatMsg(req, resp);
                break;
            case "/bargain":
                submitBargain(req, resp);
                break;
            case "/dealAgree":
                agreeBargain(req, resp);
                break;
            case "/msgList":
                loadMsgList(req, resp);
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/goods/list.jsp");
                break;
        }
    }

    // 打开/创建聊天会话
    private void openChatSession(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession();
        User loginUser = (User) session.getAttribute("loginUser");
        Integer gid = Integer.parseInt(req.getParameter("gid"));
        Goods goods = goodsDAO.selectById(gid);
        Integer sellerUid = goods.getUid();
        Integer buyerUid = loginUser.getUid();

        // 查询是否已有会话
        ChatSession chatSession = sessionDAO.selectByBuyerSellerGoods(buyerUid, sellerUid, gid);
        if(chatSession == null) {
            ChatSession newSession = new ChatSession();
            newSession.setBuyerUid(buyerUid);
            newSession.setSellerUid(sellerUid);
            newSession.setGid(gid);
            newSession.setCreateTime(new Date());
            sessionDAO.insert(newSession);
            chatSession = sessionDAO.selectByBuyerSellerGoods(buyerUid, sellerUid, gid);
        }
        resp.sendRedirect(req.getContextPath() + "/chat/chat.jsp?sid=" + chatSession.getSid() + "&gid=" + gid);
    }

    // 发送聊天消息（文字/图片）
    private void sendChatMsg(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User loginUser = (User) session.getAttribute("loginUser");
        Integer sid = Integer.parseInt(req.getParameter("sid"));
        String content = req.getParameter("content");
        String imgPath = null;

        // 判断是否上传图片消息
        if(req.getPart("msgImg").getSubmittedFileName().length() > 0) {
            imgPath = UploadUtil.uploadImage(req, "msgImg");
        }

        ChatMsg msg = new ChatMsg();
        msg.setSid(sid);
        msg.setSendUid(loginUser.getUid());
        msg.setMsgType(imgPath == null ? 1 : 3);
        msg.setContent(content);
        msg.setMsgImg(imgPath);
        msg.setCreateTime(new Date());
        msgDAO.insert(msg);

        resp.sendRedirect(req.getContextPath() + "/chat/chat.jsp?sid=" + sid);
    }

    // 买家提交议价
    private void submitBargain(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer sid = Integer.parseInt(req.getParameter("sid"));
        Integer gid = Integer.parseInt(req.getParameter("gid"));
        BigDecimal offerPrice = new BigDecimal(req.getParameter("offerPrice"));
        HttpSession session = req.getSession();
        User buyer = (User) session.getAttribute("loginUser");
        Goods goods = goodsDAO.selectById(gid);

        BargainRecord record = new BargainRecord();
        record.setSid(sid);
        record.setGid(gid);
        record.setBuyerUid(buyer.getUid());
        record.setSellerUid(goods.getUid());
        record.setOfferPrice(offerPrice);
        record.setSellerOperate(0);
        record.setIsLock(0);
        record.setCreateTime(new Date());
        bargainDAO.insert(record);

        resp.sendRedirect(req.getContextPath() + "/chat/chat.jsp?sid=" + sid);
    }

    // 卖家同意议价，锁定商品24小时
    private void agreeBargain(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer bid = Integer.parseInt(req.getParameter("bid"));
        BargainRecord record = bargainDAO.selectById(bid);
        // 修改议价状态为同意，锁定商品
        record.setSellerOperate(1);
        record.setIsLock(1);
        record.setFinalPrice(record.getOfferPrice());
        bargainDAO.update(record);

        // 更新商品锁定状态与过期时间
        Date lockTime = new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000);
        goodsDAO.updateLockStatus(record.getGid(), 1, lockTime);

        resp.sendRedirect(req.getContextPath() + "/goods/detail.jsp?gid=" + record.getGid());
    }

    // 加载当前会话全部聊天记录
    private void loadMsgList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer sid = Integer.parseInt(req.getParameter("sid"));
        List<ChatMsg> msgList = msgDAO.selectBySid(sid);
        req.setAttribute("msgList", msgList);
        req.getRequestDispatcher("/chat/chat.jsp").forward(req, resp);
    }
}