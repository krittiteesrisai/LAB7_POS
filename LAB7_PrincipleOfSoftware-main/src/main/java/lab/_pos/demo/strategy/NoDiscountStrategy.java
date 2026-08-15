package lab._pos.demo.strategy;

import org.springframework.stereotype.Component;

@Component
public class NoDiscountStrategy implements DiscountStrategy {

    @Override
    public double calculatePrice(double originalPrice) {
        return originalPrice;
    }

    @Override
    public String getDescription() {
        return "ราคาปกติ (ไม่มีส่วนลด)";
    }
}
