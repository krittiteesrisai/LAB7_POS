package lab._pos.demo.strategy;

import org.springframework.stereotype.Component;

@Component
public class StudentDiscountStrategy implements DiscountStrategy {

    private static final double DISCOUNT_RATE = 0.10; // 10%

    @Override
    public double calculatePrice(double originalPrice) {
        return originalPrice - (originalPrice * DISCOUNT_RATE);
    }

    @Override
    public String getDescription() {
        return "ส่วนลดนักศึกษา (10%)";
    }
}
