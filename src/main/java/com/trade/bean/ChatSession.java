package com.trade.bean;

import java.util.Date;

/**
 * 聊天会话实体，对应chat_session表
 * 一个买家+卖家+商品对应唯一会话
 */
public class ChatSession {
    private Integer sid;
    private Integer buyerUid;
    private Integer sellerUid;
    private Integer gid;
    private Date createTime;

    // JavaBean无参构造
    public ChatSession() {}

    public ChatSession(Integer sid, Integer buyerUid, Integer sellerUid, Integer gid, Date createTime) {
        this.sid = sid;
        this.buyerUid = buyerUid;
        this.sellerUid = sellerUid;
        this.gid = gid;
        this.createTime = createTime;
    }

    // getter & setter
    public Integer getSid() {
        return sid;
    }

    public void setSid(Integer sid) {
        this.sid = sid;
    }

    public Integer getBuyerUid() {
        return buyerUid;
    }

    public void setBuyerUid(Integer buyerUid) {
        this.buyerUid = buyerUid;
    }

    public Integer getSellerUid() {
        return sellerUid;
    }

    public void setSellerUid(Integer sellerUid) {
        this.sellerUid = sellerUid;
    }

    public Integer getGid() {
        return gid;
    }

    public void setGid(Integer gid) {
        this.gid = gid;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}