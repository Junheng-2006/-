package com.trade.bean;

import java.util.Date;

/**
 * 用户实体类，对应数据库 user 表
 */
public class User {
    private Integer uid;         // 用户id
    private String username;     // 学号/账号
    private String password;     // MD5加密密码
    private String phone;        // 手机号
    private String realName;     // 真实姓名
    private String college;      // 学院
    private String dorm;         // 宿舍楼
    private String avatar;       // 头像路径
    private Integer credit;      // 信用分
    private Integer status;      // 1正常 0封禁
    private Date createTime;     // 创建时间

    // 无参构造（JavaBean强制要求，反射实例化需要）
    public User() {
    }

    // 全参构造
    public User(Integer uid, String username, String password, String phone, String realName, String college, String dorm, String avatar, Integer credit, Integer status, Date createTime) {
        this.uid = uid;
        this.username = username;
        this.password = password;
        this.phone = phone;
        this.realName = realName;
        this.college = college;
        this.dorm = dorm;
        this.avatar = avatar;
        this.credit = credit;
        this.status = status;
        this.createTime = createTime;
    }

    // Getter & Setter 所有属性
    public Integer getUid() {
        return uid;
    }

    public void setUid(Integer uid) {
        this.uid = uid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getDorm() {
        return dorm;
    }

    public void setDorm(String dorm) {
        this.dorm = dorm;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public Integer getCredit() {
        return credit;
    }

    public void setCredit(Integer credit) {
        this.credit = credit;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}