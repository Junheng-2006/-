package com.trade.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 毕业季折扣：折后向上取整，最低1元
 */
public class GradSaleDiscount implements DiscountStrategyCalc {
    @Override
    public BigDecimal calcPrice(BigDecimal originPrice, BigDecimal discountRate) {
        BigDecimal result = originPrice.multiply(discountRate).setScale(2, RoundingMode.CEILING);
        BigDecimal minPrice = new BigDecimal("1.00");
        return result.compareTo(minPrice) < 0 ? minPrice : result;
    }
}