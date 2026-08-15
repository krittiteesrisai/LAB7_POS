package lab._pos.demo.strategy;

import org.springframework.stereotype.Component;

/**
 * Context class ของ Strategy Pattern
 * - DIP: ไม่ new Strategy ตรงๆ แต่รับ Strategy ผ่าน constructor (Spring inject มาให้)
 * - OCP: ถ้าจะเพิ่มส่วนลดใหม่ (เช่น VIP 30%) แค่สร้างคลาสใหม่ implements DiscountStrategy
 *        แล้วเพิ่ม case ใน switch นี้เท่านั้น ไม่ต้องแก้โค้ดเดิมที่อื่น (GameService ไม่ต้องแก้เลย)
 */
@Component
public class DiscountContext {

    private final NoDiscountStrategy noDiscountStrategy;
    private final StudentDiscountStrategy studentDiscountStrategy;
    private final SeasonalSaleStrategy seasonalSaleStrategy;

    // Constructor Injection (DIP)
    public DiscountContext(NoDiscountStrategy noDiscountStrategy,
                            StudentDiscountStrategy studentDiscountStrategy,
                            SeasonalSaleStrategy seasonalSaleStrategy) {
        this.noDiscountStrategy = noDiscountStrategy;
        this.studentDiscountStrategy = studentDiscountStrategy;
        this.seasonalSaleStrategy = seasonalSaleStrategy;
    }

    public DiscountStrategy getStrategy(String discountType) {
        if (discountType == null) {
            return noDiscountStrategy;
        }
        switch (discountType.toUpperCase()) {
            case "STUDENT":
                return studentDiscountStrategy;
            case "SEASONAL":
                return seasonalSaleStrategy;
            case "NONE":
            default:
                return noDiscountStrategy;
        }
    }

    public double calculateNetPrice(double originalPrice, String discountType) {
        DiscountStrategy strategy = getStrategy(discountType);
        return strategy.calculatePrice(originalPrice);
    }
}
