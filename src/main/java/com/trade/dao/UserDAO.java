package com.trade.dao;

import com.trade.dao.base.BaseDAO;
import com.trade.bean.User;

/**
 * 用户表专属DAO接口，继承通用BaseDAO
 */
public interface UserDAO extends BaseDAO<User> {
    // 额外独有方法：根据账号查询用户（登录、注册查重）
    User selectByUsername(String username);
}