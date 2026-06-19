package com.trade.dao;

import com.trade.dao.base.BaseDAO;
import com.trade.bean.ChatSession;

public interface ChatSessionDAO extends BaseDAO<ChatSession> {
    // 根据买家、卖家、商品id查询会话（不存在则新建）
    ChatSession selectByBuyerSellerGoods(Integer buyerUid, Integer sellerUid, Integer gid);
}