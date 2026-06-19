package com.trade.dao;

import com.trade.dao.base.BaseDAO;
import com.trade.bean.DiscountStrategy;
import java.util.List;

public interface DiscountStrategyDAO extends BaseDAO<DiscountStrategy> {
    // 查询所有启用的折扣策略
    List<DiscountStrategy> selectOpenStrategy();
}