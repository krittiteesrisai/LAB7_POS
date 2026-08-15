package lab._pos.demo.strategy;

import org.springframework.stereotype.Component;

@Component
public class SeasonalSaleStrategy implements DiscountStrategy {

    private static final double DISCOUNT_RATE = 0.20; // 20%

    @Override
    public double calculatePrice(double originalPrice) {
        return originalPrice - (originalPrice * DISCOUNT_RATE);
    }

    @Override
    public String getDescription() {
        return "ส่วนลดเทศกาล (20%)";
    }
}
