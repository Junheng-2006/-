package com.trade.bean;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 闲置商品实体，对应 goods 表
 */
public class Goods {
    private Integer gid;            // 商品主键
    private Integer uid;            // 发布者用户id
    private Integer cid;            // 分类id
    private String title;           // 商品标题
    private String description;     // 商品描述
    private BigDecimal price;       // 原价（BigDecimal存金额，避免浮点误差）
    private Integer oldLevel;       // 新旧程度1-5
    private String imgUrl;          // 多图逗号分隔
    private Integer browseCount;    // 浏览量
    private Integer lockStatus;     // 0未锁定 1已锁定
    private Date lockTime;          // 锁定过期时间
    private Integer status;         // 1正常 0下架
    private Date createTime;        // 发布时间

    // 无参构造
    public Goods() {
    }

    // 全参构造
    public Goods(Integer gid, Integer uid, Integer cid, String title, String description, BigDecimal price, Integer oldLevel, String imgUrl, Integer browseCount, Integer lockStatus, Date lockTime, Integer status, Date createTime) {
        this.gid = gid;
        this.uid = uid;
        this.cid = cid;
        this.title = title;
        this.description = description;
        this.price = price;
        this.oldLevel = oldLevel;
        this.imgUrl = imgUrl;
        this.browseCount = browseCount;
        this.lockStatus = lockStatus;
        this.lockTime = lockTime;
        this.status = status;
        this.createTime = createTime;
    }

    // getter setter
    public Integer getGid() {
        return gid;
    }

    public void setGid(Integer gid) {
        this.gid = gid;
    }

    public Integer getUid() {
        return uid;
    }

    public void setUid(Integer uid) {
        this.uid = uid;
    }

    public Integer getCid() {
        return cid;
    }

    public void setCid(Integer cid) {
        this.cid = cid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getOldLevel() {
        return oldLevel;
    }

    public void setOldLevel(Integer oldLevel) {
        this.oldLevel = oldLevel;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public Integer getBrowseCount() {
        return browseCount;
    }

    public void setBrowseCount(Integer browseCount) {
        this.browseCount = browseCount;
    }

    public Integer getLockStatus() {
        return lockStatus;
    }

    public void setLockStatus(Integer lockStatus) {
        this.lockStatus = lockStatus;
    }

    public Date getLockTime() {
        return lockTime;
    }

    public void setLockTime(Date lockTime) {
        this.lockTime = lockTime;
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