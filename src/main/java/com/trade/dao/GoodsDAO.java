package com.trade.dao;

import com.trade.dao.base.BaseDAO;
import com.trade.bean.Goods;
import java.util.List;

public interface GoodsDAO extends BaseDAO<Goods> {
    // 根据发布者uid查询自己发布的所有商品
    List<Goods> selectByUid(Integer uid);
    // 根据分类cid查询商品列表
    List<Goods> selectByCid(Integer cid);
    // 更新商品锁定状态（议价达成锁定24小时）
    int updateLockStatus(Integer gid, Integer lockStatus, java.util.Date lockTime);
}