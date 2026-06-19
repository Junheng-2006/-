package com.trade.dao.impl;

import com.trade.dao.GoodsDAO;
import com.trade.bean.Goods;
import com.trade.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class GoodsDAOImpl implements GoodsDAO {
    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    @Override
    public int insert(Goods goods) {
        int rows = 0;
        String sql = "INSERT INTO goods(uid,cid,title,description,price,old_level,img_url,browse_count,lock_status,lock_time,status) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, goods.getUid());
            pstmt.setInt(2, goods.getCid());
            pstmt.setString(3, goods.getTitle());
            pstmt.setString(4, goods.getDescription());
            pstmt.setBigDecimal(5, goods.getPrice());
            pstmt.setInt(6, goods.getOldLevel());
            pstmt.setString(7, goods.getImgUrl());
            pstmt.setInt(8, goods.getBrowseCount());
            pstmt.setInt(9, goods.getLockStatus());
            pstmt.setTimestamp(10, goods.getLockTime() == null ? null : new java.sql.Timestamp(goods.getLockTime().getTime()));
            pstmt.setInt(11, goods.getStatus());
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
        String sql = "DELETE FROM goods WHERE gid=?";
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
    public int update(Goods goods) {
        int rows = 0;
        String sql = "UPDATE goods SET uid=?,cid=?,title=?,description=?,price=?,old_level=?,img_url=?,browse_count=?,lock_status=?,lock_time=?,status=? WHERE gid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, goods.getUid());
            pstmt.setInt(2, goods.getCid());
            pstmt.setString(3, goods.getTitle());
            pstmt.setString(4, goods.getDescription());
            pstmt.setBigDecimal(5, goods.getPrice());
            pstmt.setInt(6, goods.getOldLevel());
            pstmt.setString(7, goods.getImgUrl());
            pstmt.setInt(8, goods.getBrowseCount());
            pstmt.setInt(9, goods.getLockStatus());
            pstmt.setTimestamp(10, goods.getLockTime() == null ? null : new java.sql.Timestamp(goods.getLockTime().getTime()));
            pstmt.setInt(11, goods.getStatus());
            pstmt.setInt(12, goods.getGid());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }

    @Override
    public Goods selectById(Integer id) {
        Goods goods = null;
        String sql = "SELECT * FROM goods WHERE gid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                goods = new Goods();
                goods.setGid(rs.getInt("gid"));
                goods.setUid(rs.getInt("uid"));
                goods.setCid(rs.getInt("cid"));
                goods.setTitle(rs.getString("title"));
                goods.setDescription(rs.getString("description"));
                goods.setPrice(rs.getBigDecimal("price"));
                goods.setOldLevel(rs.getInt("old_level"));
                goods.setImgUrl(rs.getString("img_url"));
                goods.setBrowseCount(rs.getInt("browse_count"));
                goods.setLockStatus(rs.getInt("lock_status"));
                goods.setLockTime(rs.getTimestamp("lock_time"));
                goods.setStatus(rs.getInt("status"));
                goods.setCreateTime(rs.getTimestamp("create_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return goods;
    }

    @Override
    public List<Goods> selectAll() {
        List<Goods> list = new ArrayList<>();
        String sql = "SELECT * FROM goods ORDER BY create_time DESC";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Goods goods = new Goods();
                goods.setGid(rs.getInt("gid"));
                goods.setUid(rs.getInt("uid"));
                goods.setCid(rs.getInt("cid"));
                goods.setTitle(rs.getString("title"));
                goods.setDescription(rs.getString("description"));
                goods.setPrice(rs.getBigDecimal("price"));
                goods.setOldLevel(rs.getInt("old_level"));
                goods.setImgUrl(rs.getString("img_url"));
                goods.setBrowseCount(rs.getInt("browse_count"));
                goods.setLockStatus(rs.getInt("lock_status"));
                goods.setLockTime(rs.getTimestamp("lock_time"));
                goods.setStatus(rs.getInt("status"));
                goods.setCreateTime(rs.getTimestamp("create_time"));
                list.add(goods);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 根据发布者id查询商品
    @Override
    public List<Goods> selectByUid(Integer uid) {
        List<Goods> list = new ArrayList<>();
        String sql = "SELECT * FROM goods WHERE uid=? ORDER BY create_time DESC";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, uid);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Goods goods = new Goods();
                goods.setGid(rs.getInt("gid"));
                goods.setUid(rs.getInt("uid"));
                goods.setCid(rs.getInt("cid"));
                goods.setTitle(rs.getString("title"));
                goods.setDescription(rs.getString("description"));
                goods.setPrice(rs.getBigDecimal("price"));
                goods.setOldLevel(rs.getInt("old_level"));
                goods.setImgUrl(rs.getString("img_url"));
                goods.setBrowseCount(rs.getInt("browse_count"));
                goods.setLockStatus(rs.getInt("lock_status"));
                goods.setLockTime(rs.getTimestamp("lock_time"));
                goods.setStatus(rs.getInt("status"));
                goods.setCreateTime(rs.getTimestamp("create_time"));
                list.add(goods);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 根据分类查询商品
    @Override
    public List<Goods> selectByCid(Integer cid) {
        List<Goods> list = new ArrayList<>();
        String sql = "SELECT * FROM goods WHERE cid=? ORDER BY create_time DESC";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, cid);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Goods goods = new Goods();
                goods.setGid(rs.getInt("gid"));
                goods.setUid(rs.getInt("uid"));
                goods.setCid(rs.getInt("cid"));
                goods.setTitle(rs.getString("title"));
                goods.setDescription(rs.getString("description"));
                goods.setPrice(rs.getBigDecimal("price"));
                goods.setOldLevel(rs.getInt("old_level"));
                goods.setImgUrl(rs.getString("img_url"));
                goods.setBrowseCount(rs.getInt("browse_count"));
                goods.setLockStatus(rs.getInt("lock_status"));
                goods.setLockTime(rs.getTimestamp("lock_time"));
                goods.setStatus(rs.getInt("status"));
                goods.setCreateTime(rs.getTimestamp("create_time"));
                list.add(goods);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    // 更新商品锁定状态
    @Override
    public int updateLockStatus(Integer gid, Integer lockStatus, Date lockTime) {
        int rows = 0;
        String sql = "UPDATE goods SET lock_status=?,lock_time=? WHERE gid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, lockStatus);
            pstmt.setTimestamp(2, lockTime == null ? null : new java.sql.Timestamp(lockTime.getTime()));
            pstmt.setInt(3, gid);
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }
}