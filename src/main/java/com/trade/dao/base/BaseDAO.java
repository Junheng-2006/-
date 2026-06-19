package com.trade.dao.base;

import java.util.List;

/**
 * DAO通用父接口，封装通用CRUD
 * @param <T> 对应实体类泛型
 */
public interface BaseDAO<T> {
    // 新增一条数据
    int insert(T t);

    // 根据主键删除
    int deleteById(Integer id);

    // 修改整条数据
    int update(T t);

    // 根据主键查询单条
    T selectById(Integer id);

    // 查询全部数据
    List<T> selectAll();
}