package lab._pos.demo.repository;

import lab._pos.demo.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository (Data Access Layer)
 * - GRASP: Low Coupling / High Cohesion -> แยกหน้าที่ "เข้าถึงข้อมูล" ออกจาก Business Logic
 * - Spring Data JPA จะ implement CRUD methods (findAll, save, findById, deleteById) ให้อัตโนมัติ
 */
@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
    // ไม่ต้องเขียนอะไรเพิ่ม เว้นแต่ต้องการ custom query เช่น findByGenre(String genre)
}
