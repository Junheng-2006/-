package com.trade.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 普通闲置商品折扣：折后向下取整，不四舍五入
 */
public class NormalGoodsDiscount implements DiscountStrategyCalc {
    @Override
    public BigDecimal calcPrice(BigDecimal originPrice, BigDecimal discountRate) {
        return originPrice.multiply(discountRate).setScale(2, RoundingMode.FLOOR);
    }
}