package com.trade.dao.impl;

import com.trade.dao.ChatSessionDAO;
import com.trade.bean.ChatSession;
import com.trade.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ChatSessionDAOImpl implements ChatSessionDAO {
    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    @Override
    public int insert(ChatSession session) {
        int rows = 0;
        String sql = "INSERT INTO chat_session(buyer_uid,seller_uid,gid) VALUES (?,?,?)";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, session.getBuyerUid());
            pstmt.setInt(2, session.getSellerUid());
            pstmt.setInt(3, session.getGid());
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
        String sql = "DELETE FROM chat_session WHERE sid=?";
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
    public int update(ChatSession session) {
        int rows = 0;
        String sql = "UPDATE chat_session SET buyer_uid=?,seller_uid=?,gid=? WHERE sid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, session.getBuyerUid());
            pstmt.setInt(2, session.getSellerUid());
            pstmt.setInt(3, session.getGid());
            pstmt.setInt(4, session.getSid());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }

    @Override
    public ChatSession selectById(Integer id) {
        ChatSession session = null;
        String sql = "SELECT * FROM chat_session WHERE sid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                session = new ChatSession();
                session.setSid(rs.getInt("sid"));
                session.setBuyerUid(rs.getInt("buyer_uid"));
                session.setSellerUid(rs.getInt("seller_uid"));
                session.setGid(rs.getInt("gid"));
                session.setCreateTime(rs.getTimestamp("create_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return session;
    }

    @Override
    public List<ChatSession> selectAll() {
        List<ChatSession> list = new ArrayList<>();
        String sql = "SELECT * FROM chat_session ORDER BY create_time DESC";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ChatSession session = new ChatSession();
                session.setSid(rs.getInt("sid"));
                session.setBuyerUid(rs.getInt("buyer_uid"));
                session.setSellerUid(rs.getInt("seller_uid"));
                session.setGid(rs.getInt("gid"));
                session.setCreateTime(rs.getTimestamp("create_time"));
                list.add(session);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    @Override
    public ChatSession selectByBuyerSellerGoods(Integer buyerUid, Integer sellerUid, Integer gid) {
        ChatSession session = null;
        String sql = "SELECT * FROM chat_session WHERE buyer_uid=? AND seller_uid=? AND gid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, buyerUid);
            pstmt.setInt(2, sellerUid);
            pstmt.setInt(3, gid);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                session = new ChatSession();
                session.setSid(rs.getInt("sid"));
                session.setBuyerUid(rs.getInt("buyer_uid"));
                session.setSellerUid(rs.getInt("seller_uid"));
                session.setGid(rs.getInt("gid"));
                session.setCreateTime(rs.getTimestamp("create_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return session;
    }
}