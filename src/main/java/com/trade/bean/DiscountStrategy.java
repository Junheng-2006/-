package com.trade.bean;

import java.math.BigDecimal;

/**
 * 优惠策略实体，对应discount_strategy表
 */
public class DiscountStrategy {
    private Integer did;
    private String strategyName;
    private BigDecimal discountValue; //折扣系数 0.8=8折
    private Integer type; //1教材 2积分9折 3毕业季满减
    private Integer isOpen; //1启用 0关闭

    public DiscountStrategy() {}

    public DiscountStrategy(Integer did, String strategyName, BigDecimal discountValue, Integer type, Integer isOpen) {
        this.did = did;
        this.strategyName = strategyName;
        this.discountValue = discountValue;
        this.type = type;
        this.isOpen = isOpen;
    }

    // getter setter
    public Integer getDid() {
        return did;
    }

    public void setDid(Integer did) {
        this.did = did;
    }

    public String getStrategyName() {
        return strategyName;
    }

    public void setStrategyName(String strategyName) {
        this.strategyName = strategyName;
    }

    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(BigDecimal discountValue) {
        this.discountValue = discountValue;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getIsOpen() {
        return isOpen;
    }

    public void setIsOpen(Integer isOpen) {
        this.isOpen = isOpen;
    }
}