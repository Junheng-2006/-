package com.trade.bean;

import java.util.Date;

/**
 * 聊天消息实体，对应chat_msg表
 * msg_type：1普通文字 2议价报价 3系统通知
 */
public class ChatMsg {
    private Integer mid;
    private Integer sid;
    private Integer sendUid;
    private Integer msgType;
    private String content;
    private String msgImg;
    private Date createTime;

    public ChatMsg() {}

    public ChatMsg(Integer mid, Integer sid, Integer sendUid, Integer msgType, String content, String msgImg, Date createTime) {
        this.mid = mid;
        this.sid = sid;
        this.sendUid = sendUid;
        this.msgType = msgType;
        this.content = content;
        this.msgImg = msgImg;
        this.createTime = createTime;
    }

    // getter setter
    public Integer getMid() {
        return mid;
    }

    public void setMid(Integer mid) {
        this.mid = mid;
    }

    public Integer getSid() {
        return sid;
    }

    public void setSid(Integer sid) {
        this.sid = sid;
    }

    public Integer getSendUid() {
        return sendUid;
    }

    public void setSendUid(Integer sendUid) {
        this.sendUid = sendUid;
    }

    public Integer getMsgType() {
        return msgType;
    }

    public void setMsgType(Integer msgType) {
        this.msgType = msgType;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getMsgImg() {
        return msgImg;
    }

    public void setMsgImg(String msgImg) {
        this.msgImg = msgImg;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}