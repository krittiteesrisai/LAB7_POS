package lab._pos.demo.Service;

import lab._pos.demo.model.Game;
import lab._pos.demo.repository.GameRepository;
import lab._pos.demo.strategy.DiscountContext;
import lab._pos.demo.strategy.DiscountStrategy;

import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service Layer (Business Logic)
 * - GRASP: High Cohesion (ทำหน้าที่เดียวคือจัดการ logic ของ Game)
 *          Low Coupling (ไม่ผูกกับ Controller หรือรายละเอียดของ Strategy โดยตรง)
 * - DIP: พึ่งพา Abstraction (GameRepository interface, DiscountContext) ผ่าน Constructor Injection
 */
@Service
public class GameService {

    private final GameRepository gameRepository;
    private final DiscountContext discountContext;

    public GameService(GameRepository gameRepository, DiscountContext discountContext) {
        this.gameRepository = gameRepository;
        this.discountContext = discountContext;
    }

    // READ: ดึงเกมทั้งหมด พร้อมคำนวณราคาสุทธิผ่าน Strategy Pattern ก่อนส่งให้ Controller
   public List<Game> getAllGames() {
    List<Game> games = gameRepository.findAll();
    for (Game g : games) {
        DiscountStrategy strategy = discountContext.getStrategy(g.getDiscountType());
        g.setFinalPrice(strategy.calculatePrice(g.getPrice()));
        g.setDiscountName(strategy.getDescription());
    }
    return games;
}

    public Game getGameById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ไม่พบเกม id: " + id));
    }

    // CREATE
    public Game saveGame(Game game) {
        return gameRepository.save(game);
    }

    // UPDATE
    public Game updateGame(Long id, Game updatedGame) {
        Game existing = getGameById(id);
        existing.setTitle(updatedGame.getTitle());
        existing.setGenre(updatedGame.getGenre());
        existing.setPlatform(updatedGame.getPlatform());
        existing.setRating(updatedGame.getRating());
        existing.setReleaseDate(updatedGame.getReleaseDate());
        existing.setPrice(updatedGame.getPrice());
        existing.setDiscountType(updatedGame.getDiscountType());
        return gameRepository.save(existing);
    }

    // DELETE
    public void deleteGame(Long id) {
        gameRepository.deleteById(id);
    }
}
