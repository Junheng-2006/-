package com.trade.dao.impl;

import com.trade.dao.DiscountStrategyDAO;
import com.trade.bean.DiscountStrategy;
import com.trade.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DiscountStrategyDAOImpl implements DiscountStrategyDAO {
    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    @Override
    public int insert(DiscountStrategy strategy) {
        int rows = 0;
        String sql = "INSERT INTO discount_strategy(strategy_name,discount_value,type,is_open) VALUES (?,?,?,?)";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, strategy.getStrategyName());
            pstmt.setBigDecimal(2, strategy.getDiscountValue());
            pstmt.setInt(3, strategy.getType());
            pstmt.setInt(4, strategy.getIsOpen());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }

    @Override
    public int deleteById(Integer id) {
        int rows = 0;
        String sql = "DELETE FROM discount_strategy WHERE did=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }

    @Override
    public int update(DiscountStrategy strategy) {
        int rows = 0;
        String sql = "UPDATE discount_strategy SET strategy_name=?,discount_value=?,type=?,is_open=? WHERE did=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, strategy.getStrategyName());
            pstmt.setBigDecimal(2, strategy.getDiscountValue());
            pstmt.setInt(3, strategy.getType());
            pstmt.setInt(4, strategy.getIsOpen());
            pstmt.setInt(5, strategy.getDid());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }

    @Override
    public DiscountStrategy selectById(Integer id) {
        DiscountStrategy strategy = null;
        String sql = "SELECT * FROM discount_strategy WHERE did=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                strategy = new DiscountStrategy();
                strategy.setDid(rs.getInt("did"));
                strategy.setStrategyName(rs.getString("strategy_name"));
                strategy.setDiscountValue(rs.getBigDecimal("discount_value"));
                strategy.setType(rs.getInt("type"));
                strategy.setIsOpen(rs.getInt("is_open"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return strategy;
    }

    @Override
    public List<DiscountStrategy> selectAll() {
        List<DiscountStrategy> list = new ArrayList<>();
        String sql = "SELECT * FROM discount_strategy";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                DiscountStrategy strategy = new DiscountStrategy();
                strategy.setDid(rs.getInt("did"));
                strategy.setStrategyName(rs.getString("strategy_name"));
                strategy.setDiscountValue(rs.getBigDecimal("discount_value"));
                strategy.setType(rs.getInt("type"));
                strategy.setIsOpen(rs.getInt("is_open"));
                list.add(strategy);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    @Override
    public List<DiscountStrategy> selectOpenStrategy() {
        List<DiscountStrategy> list = new ArrayList<>();
        String sql = "SELECT * FROM discount_strategy WHERE is_open=1";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                DiscountStrategy strategy = new DiscountStrategy();
                strategy.setDid(rs.getInt("did"));
                strategy.setStrategyName(rs.getString("strategy_name"));
                strategy.setDiscountValue(rs.getBigDecimal("discount_value"));
                strategy.setType(rs.getInt("type"));
                strategy.setIsOpen(rs.getInt("is_open"));
                list.add(strategy);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }
}