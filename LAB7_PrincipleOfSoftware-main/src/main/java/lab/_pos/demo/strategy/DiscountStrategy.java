package lab._pos.demo.strategy;

/**
 * Strategy Interface
 * - ISP (Interface Segregation Principle): มีแค่ method เดียวเท่าที่จำเป็น
 * - LSP: Strategy ทุกตัวที่ implement นี้ ต้องแทนกันได้อย่างสมบูรณ์
 */
public interface DiscountStrategy {
    double calculatePrice(double originalPrice);

    // ใช้บอกชื่อส่วนลดสำหรับแสดงผลใน list.html เช่น "ส่วนลดนักศึกษา (10%)"
    String getDescription();
}
