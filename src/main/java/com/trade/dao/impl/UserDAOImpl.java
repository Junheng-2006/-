package com.trade.dao.impl;

import com.trade.dao.UserDAO;
import com.trade.dao.base.BaseDAO;
import com.trade.bean.User;
import com.trade.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAOImpl implements UserDAO {
    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    // 新增用户
    @Override
    public int insert(User user) {
        int rows = 0;
        String sql = "INSERT INTO user(username,password,phone,real_name,college,dorm,avatar,credit,status) VALUES (?,?,?,?,?,?,?,?,?)";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getPhone());
            pstmt.setString(4, user.getRealName());
            pstmt.setString(5, user.getCollege());
            pstmt.setString(6, user.getDorm());
            pstmt.setString(7, user.getAvatar());
            pstmt.setInt(8, user.getCredit());
            pstmt.setInt(9, user.getStatus());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }

    // 根据uid删除
    @Override
    public int deleteById(Integer id) {
        int rows = 0;
        String sql = "DELETE FROM user WHERE uid=?";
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

    // 修改用户信息
    @Override
    public int update(User user) {
        int rows = 0;
        String sql = "UPDATE user SET username=?,password=?,phone=?,real_name=?,college=?,dorm=?,avatar=?,credit=?,status=? WHERE uid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getPhone());
            pstmt.setString(4, user.getRealName());
            pstmt.setString(5, user.getCollege());
            pstmt.setString(6, user.getDorm());
            pstmt.setString(7, user.getAvatar());
            pstmt.setInt(8, user.getCredit());
            pstmt.setInt(9, user.getStatus());
            pstmt.setInt(10, user.getUid());
            rows = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return rows;
    }

    // 根据uid查询用户
    @Override
    public User selectById(Integer id) {
        User user = null;
        String sql = "SELECT * FROM user WHERE uid=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                user = new User();
                user.setUid(rs.getInt("uid"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setRealName(rs.getString("real_name"));
                user.setCollege(rs.getString("college"));
                user.setDorm(rs.getString("dorm"));
                user.setAvatar(rs.getString("avatar"));
                user.setCredit(rs.getInt("credit"));
                user.setStatus(rs.getInt("status"));
                user.setCreateTime(rs.getTimestamp("create_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return user;
    }

    // 查询全部用户
    @Override
    public List<User> selectAll() {
        List<User> userList = new ArrayList<>();
        String sql = "SELECT * FROM user ORDER BY create_time DESC";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                User user = new User();
                user.setUid(rs.getInt("uid"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setRealName(rs.getString("real_name"));
                user.setCollege(rs.getString("college"));
                user.setDorm(rs.getString("dorm"));
                user.setAvatar(rs.getString("avatar"));
                user.setCredit(rs.getInt("credit"));
                user.setStatus(rs.getInt("status"));
                user.setCreateTime(rs.getTimestamp("create_time"));
                userList.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return userList;
    }

    // 根据账号查询用户（登录/查重）
    @Override
    public User selectByUsername(String username) {
        User user = null;
        String sql = "SELECT * FROM user WHERE username=?";
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                user = new User();
                user.setUid(rs.getInt("uid"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setRealName(rs.getString("real_name"));
                user.setCollege(rs.getString("college"));
                user.setDorm(rs.getString("dorm"));
                user.setAvatar(rs.getString("avatar"));
                user.setCredit(rs.getInt("credit"));
                user.setStatus(rs.getInt("status"));
                user.setCreateTime(rs.getTimestamp("create_time"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return user;
    }
}