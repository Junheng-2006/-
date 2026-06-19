package com.trade.dao.impl;

import com.trade.dao.ChatMsgDAO;
import com.trade.bean.ChatMsg;
import com.trade.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ChatMsgDAOImpl implements ChatMsgDAO {
    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    @Override
    public int insert(ChatMsg msg) {
        int rows = 0;
        String sql = "INSERT INTO chat_msg(sid,send_uid,msg_type,content,msg_img) VALUES (?,?,?,?,?)";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, msg.getSid());
            pstmt.setInt(2, msg.getSendUid());
            pstmt.setInt(3, msg.getMsgType());
            pstmt.setString(4, msg.getContent());
            pstmt.setString(5, msg.getMsgImg());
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
        String sql = "DELETE FROM chat_msg WHERE mid=?";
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
    public int update(ChatMsg msg) {
        int rows = 0;
        String sql = "UPDATE chat_msg SET sid=?,send_uid=?,msg_type=?,content=?,msg_img=? WHERE mid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, msg.getSid());
            pstmt.setInt(2, msg.getSendUid());
            pstmt.setInt(3, msg.getMsgType());
            pstmt.setString(4, msg.getContent());
            pstmt.setString(5, msg.getMsgImg());
            pstmt.setInt(6, msg.getMid());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }

    @Override
    public ChatMsg selectById(Integer id) {
        ChatMsg msg = null;
        String sql = "SELECT * FROM chat_msg WHERE mid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                msg = new ChatMsg();
                msg.setMid(rs.getInt("mid"));
                msg.setSid(rs.getInt("sid"));
                msg.setSendUid(rs.getInt("send_uid"));
                msg.setMsgType(rs.getInt("msg_type"));
                msg.setContent(rs.getString("content"));
                msg.setMsgImg(rs.getString("msg_img"));
                msg.setCreateTime(rs.getTimestamp("create_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return msg;
    }

    @Override
    public List<ChatMsg> selectAll() {
        List<ChatMsg> list = new ArrayList<>();
        String sql = "SELECT * FROM chat_msg ORDER BY create_time ASC";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ChatMsg msg = new ChatMsg();
                msg.setMid(rs.getInt("mid"));
                msg.setSid(rs.getInt("sid"));
                msg.setSendUid(rs.getInt("send_uid"));
                msg.setMsgType(rs.getInt("msg_type"));
                msg.setContent(rs.getString("content"));
                msg.setMsgImg(rs.getString("msg_img"));
                msg.setCreateTime(rs.getTimestamp("create_time"));
                list.add(msg);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    @Override
    public List<ChatMsg> selectBySid(Integer sid) {
        List<ChatMsg> list = new ArrayList<>();
        String sql = "SELECT * FROM chat_msg WHERE sid=? ORDER BY create_time ASC";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, sid);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ChatMsg msg = new ChatMsg();
                msg.setMid(rs.getInt("mid"));
                msg.setSid(rs.getInt("sid"));
                msg.setSendUid(rs.getInt("send_uid"));
                msg.setMsgType(rs.getInt("msg_type"));
                msg.setContent(rs.getString("content"));
                msg.setMsgImg(rs.getString("msg_img"));
                msg.setCreateTime(rs.getTimestamp("create_time"));
                list.add(msg);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }
}