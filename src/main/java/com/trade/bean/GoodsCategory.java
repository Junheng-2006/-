package com.trade.bean;

/**
 * 商品分类实体，对应 goods_category 表
 */
public class GoodsCategory {
    private Integer cid;    // 分类主键
    private String cname;   // 分类名称：教材教辅/数码电子等

    // JavaBean规范：无参构造
    public GoodsCategory() {
    }

    // 全参构造
    public GoodsCategory(Integer cid, String cname) {
        this.cid = cid;
        this.cname = cname;
    }

    // getter setter
    public Integer getCid() {
        return cid;
    }

    public void setCid(Integer cid) {
        this.cid = cid;
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }
}