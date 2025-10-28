import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    @Test
    void testInitialScore() {
        assertEquals(0, game.getScore());
    }

    @Test
    void testGameStartsWithSnake() {
        assertNotNull(game.getSnake());
    }

    @Test
    void testFoodSpawn() {
        game.spawnFood();
        assertNotNull(game.getFood());
    }

    @Test
    void testSnakeGrowthOnFoodConsumption() {
        int initialLength = game.getSnake().getLength();
        game.spawnFood();
        game.getSnake().move(); // Assuming move method also checks for food consumption
        game.checkCollisionWithFood();
        assertEquals(initialLength + 1, game.getSnake().getLength());
    }

    @Test
    void testGameOverCondition() {
        game.getSnake().setPosition(0, 0); // Assuming this is a wall position
        game.getSnake().move();
        assertTrue(game.isGameOver());
    }
}