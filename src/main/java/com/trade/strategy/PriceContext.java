package com.trade.strategy;

import java.math.BigDecimal;

/**
 * 价格计算上下文，封装策略切换逻辑
 */
public class PriceContext {
    private DiscountStrategyCalc strategy;

    // 注入当前使用的折扣策略
    public void setStrategy(DiscountStrategyCalc strategy) {
        this.strategy = strategy;
    }

    // 对外统一计算价格方法
    public BigDecimal getFinalPrice(BigDecimal originPrice, BigDecimal discountRate) {
        if (strategy == null) {
            return originPrice;
        }
        return strategy.calcPrice(originPrice, discountRate);
    }
}