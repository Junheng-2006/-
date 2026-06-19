package com.trade.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * JDBC数据库连接工具类
 * 负责获取MySQL连接、统一关闭数据库资源
 */
public class DBUtil {
    // 1. MySQL8 连接配置常量，自行修改账号密码
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/trade_db?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8mb4&allowMultiQueries=true";
    private static final String DB_USER = "root";
    // 这里改成你安装MySQL设置的密码
    private static final String DB_PWD = "111111";

    // 静态代码块：项目加载时自动注册驱动，只执行一次
    static {
        try {
            Class.forName(DRIVER_CLASS);
            System.out.println("数据库驱动加载成功");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.err.println("数据库驱动加载失败，请检查mysql依赖");
        }
    }

    /**
     * 获取数据库连接对象
     * @return Connection 连接
     * @throws SQLException 数据库连接异常
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
    }

    // ========== 三个重载关闭资源方法，统一释放数据库资源 ==========

    public static void close(Connection conn, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void close(Connection conn, PreparedStatement pstmt) {
        close(conn, pstmt, null);
    }


    public static void close(Connection conn) {
        close(conn, null, null);
    }
}