package com.trade.bean;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 议价记录实体，对应bargain_record表
 */
public class BargainRecord {
    private Integer bid;
    private Integer sid;
    private Integer gid;
    private Integer buyerUid;
    private Integer sellerUid;
    private BigDecimal offerPrice;
    private Integer sellerOperate; //0未处理 1同意 2拒绝 3反出价
    private BigDecimal finalPrice;
    private Integer isLock; //1锁定商品24小时
    private Date createTime;

    public BargainRecord() {}

    public BargainRecord(Integer bid, Integer sid, Integer gid, Integer buyerUid, Integer sellerUid, BigDecimal offerPrice, Integer sellerOperate, BigDecimal finalPrice, Integer isLock, Date createTime) {
        this.bid = bid;
        this.sid = sid;
        this.gid = gid;
        this.buyerUid = buyerUid;
        this.sellerUid = sellerUid;
        this.offerPrice = offerPrice;
        this.sellerOperate = sellerOperate;
        this.finalPrice = finalPrice;
        this.isLock = isLock;
        this.createTime = createTime;
    }

    // getter setter
    public Integer getBid() {
        return bid;
    }

    public void setBid(Integer bid) {
        this.bid = bid;
    }

    public Integer getSid() {
        return sid;
    }

    public void setSid(Integer sid) {
        this.sid = sid;
    }

    public Integer getGid() {
        return gid;
    }

    public void setGid(Integer gid) {
        this.gid = gid;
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

    public BigDecimal getOfferPrice() {
        return offerPrice;
    }

    public void setOfferPrice(BigDecimal offerPrice) {
        this.offerPrice = offerPrice;
    }

    public Integer getSellerOperate() {
        return sellerOperate;
    }

    public void setSellerOperate(Integer sellerOperate) {
        this.sellerOperate = sellerOperate;
    }

    public BigDecimal getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(BigDecimal finalPrice) {
        this.finalPrice = finalPrice;
    }

    public Integer getIsLock() {
        return isLock;
    }

    public void setIsLock(Integer isLock) {
        this.isLock = isLock;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}