package com.trade.dao.impl;

import com.trade.dao.BargainRecordDAO;
import com.trade.bean.BargainRecord;
import com.trade.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BargainRecordDAOImpl implements BargainRecordDAO {
    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    @Override
    public int insert(BargainRecord record) {
        int rows = 0;
        String sql = "INSERT INTO bargain_record(sid,gid,buyer_uid,seller_uid,offer_price,seller_operate,final_price,is_lock) VALUES (?,?,?,?,?,?,?,?)";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, record.getSid());
            pstmt.setInt(2, record.getGid());
            pstmt.setInt(3, record.getBuyerUid());
            pstmt.setInt(4, record.getSellerUid());
            pstmt.setBigDecimal(5, record.getOfferPrice());
            pstmt.setInt(6, record.getSellerOperate());
            pstmt.setBigDecimal(7, record.getFinalPrice());
            pstmt.setInt(8, record.getIsLock());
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
        String sql = "DELETE FROM bargain_record WHERE bid=?";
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
    public int update(BargainRecord record) {
        int rows = 0;
        String sql = "UPDATE bargain_record SET sid=?,gid=?,buyer_uid=?,seller_uid=?,offer_price=?,seller_operate=?,final_price=?,is_lock=? WHERE bid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, record.getSid());
            pstmt.setInt(2, record.getGid());
            pstmt.setInt(3, record.getBuyerUid());
            pstmt.setInt(4, record.getSellerUid());
            pstmt.setBigDecimal(5, record.getOfferPrice());
            pstmt.setInt(6, record.getSellerOperate());
            pstmt.setBigDecimal(7, record.getFinalPrice());
            pstmt.setInt(8, record.getIsLock());
            pstmt.setInt(9, record.getBid());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }

    @Override
    public BargainRecord selectById(Integer id) {
        BargainRecord record = null;
        String sql = "SELECT * FROM bargain_record WHERE bid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                record = new BargainRecord();
                record.setBid(rs.getInt("bid"));
                record.setSid(rs.getInt("sid"));
                record.setGid(rs.getInt("gid"));
                record.setBuyerUid(rs.getInt("buyer_uid"));
                record.setSellerUid(rs.getInt("seller_uid"));
                record.setOfferPrice(rs.getBigDecimal("offer_price"));
                record.setSellerOperate(rs.getInt("seller_operate"));
                record.setFinalPrice(rs.getBigDecimal("final_price"));
                record.setIsLock(rs.getInt("is_lock"));
                record.setCreateTime(rs.getTimestamp("create_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return record;
    }

    @Override
    public List<BargainRecord> selectAll() {
        List<BargainRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM bargain_record ORDER BY create_time DESC";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                BargainRecord record = new BargainRecord();
                record.setBid(rs.getInt("bid"));
                record.setSid(rs.getInt("sid"));
                record.setGid(rs.getInt("gid"));
                record.setBuyerUid(rs.getInt("buyer_uid"));
                record.setSellerUid(rs.getInt("seller_uid"));
                record.setOfferPrice(rs.getBigDecimal("offer_price"));
                record.setSellerOperate(rs.getInt("seller_operate"));
                record.setFinalPrice(rs.getBigDecimal("final_price"));
                record.setIsLock(rs.getInt("is_lock"));
                record.setCreateTime(rs.getTimestamp("create_time"));
                list.add(record);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    @Override
    public List<BargainRecord> selectByGid(Integer gid) {
        List<BargainRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM bargain_record WHERE gid=? ORDER BY create_time DESC";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, gid);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                BargainRecord record = new BargainRecord();
                record.setBid(rs.getInt("bid"));
                record.setSid(rs.getInt("sid"));
                record.setGid(rs.getInt("gid"));
                record.setBuyerUid(rs.getInt("buyer_uid"));
                record.setSellerUid(rs.getInt("seller_uid"));
                record.setOfferPrice(rs.getBigDecimal("offer_price"));
                record.setSellerOperate(rs.getInt("seller_operate"));
                record.setFinalPrice(rs.getBigDecimal("final_price"));
                record.setIsLock(rs.getInt("is_lock"));
                record.setCreateTime(rs.getTimestamp("create_time"));
                list.add(record);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }
}