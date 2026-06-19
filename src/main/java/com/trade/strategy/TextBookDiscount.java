package com.trade.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 教材类商品折扣策略：折后四舍五入保留2位小数
 */
public class TextBookDiscount implements DiscountStrategyCalc {
    @Override
    public BigDecimal calcPrice(BigDecimal originPrice, BigDecimal discountRate) {
        return originPrice.multiply(discountRate).setScale(2, RoundingMode.HALF_UP);
    }
}