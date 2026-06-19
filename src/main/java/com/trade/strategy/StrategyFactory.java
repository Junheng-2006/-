package com.trade.strategy;

/**
 * 策略工厂，根据折扣类型type返回对应策略实例
 * type 1=教材 2=普通商品 3=毕业季
 */
public class StrategyFactory {
    public static DiscountStrategyCalc getStrategyByType(Integer type) {
        DiscountStrategyCalc strategy;
        if (type == null) {
            strategy = new NormalGoodsDiscount();
        } else {
            switch (type) {
                case 1:
                    strategy = new TextBookDiscount();
                    break;
                case 3:
                    strategy = new GradSaleDiscount();
                    break;
                default:
                    strategy = new NormalGoodsDiscount();
                    break;
            }
        }
        return strategy;
    }
}