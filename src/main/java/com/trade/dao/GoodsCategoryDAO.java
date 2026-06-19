package com.trade.dao;

import com.trade.dao.base.BaseDAO;
import com.trade.bean.GoodsCategory;

public interface GoodsCategoryDAO extends BaseDAO<GoodsCategory> {
    // 分类无独有业务方法，直接继承BaseDAO通用CRUD
}