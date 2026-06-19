package com.trade.dao;

import com.trade.dao.base.BaseDAO;
import com.trade.bean.ChatMsg;
import java.util.List;

public interface ChatMsgDAO extends BaseDAO<ChatMsg> {
    // 根据会话id查询该会话所有聊天消息，按时间升序
    List<ChatMsg> selectBySid(Integer sid);
}