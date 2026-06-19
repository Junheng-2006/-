package com.trade.strategy;

import java.math.BigDecimal;

/**
 * 折扣策略顶层接口（策略模式）
 */
public interface DiscountStrategyCalc {
    /**
     * 根据原价、折扣系数计算折后价格
     * @param originPrice 商品原价
     * @param discountRate 折扣系数 0.8=8折
     * @return 折后实付价格
     */
    BigDecimal calcPrice(BigDecimal originPrice, BigDecimal discountRate);
}