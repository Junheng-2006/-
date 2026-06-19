package com.trade.dao.impl;

import com.trade.dao.GoodsCategoryDAO;
import com.trade.bean.GoodsCategory;
import com.trade.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GoodsCategoryDAOImpl implements GoodsCategoryDAO {
    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    @Override
    public int insert(GoodsCategory category) {
        int rows = 0;
        String sql = "INSERT INTO goods_category(cname) VALUES (?)";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, category.getCname());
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
        String sql = "DELETE FROM goods_category WHERE cid=?";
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
    public int update(GoodsCategory category) {
        int rows = 0;
        String sql = "UPDATE goods_category SET cname=? WHERE cid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, category.getCname());
            pstmt.setInt(2, category.getCid());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }

    @Override
    public GoodsCategory selectById(Integer id) {
        GoodsCategory category = null;
        String sql = "SELECT * FROM goods_category WHERE cid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                category = new GoodsCategory();
                category.setCid(rs.getInt("cid"));
                category.setCname(rs.getString("cname"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return category;
    }

    @Override
    public List<GoodsCategory> selectAll() {
        List<GoodsCategory> list = new ArrayList<>();
        String sql = "SELECT * FROM goods_category";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                GoodsCategory category = new GoodsCategory();
                category.setCid(rs.getInt("cid"));
                category.setCname(rs.getString("cname"));
                list.add(category);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }
}