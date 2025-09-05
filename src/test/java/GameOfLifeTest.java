import org.example.GameOfLife;
import org.example.Position;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GameOfLifeTest {

    @Test
    void stillLife_block_remainsStable() {
// Block: (0,0), (1,0), (0,1), (1,1)
        GameOfLife life = new GameOfLife(List.of(
                new Position(0,0), new Position(1,0),
                new Position(0,1), new Position(1,1)));
        Set<Position> before = life.getLive();
        life.step(5);
        assertEquals(before, life.getLive());
    }

    @Test
    void oscillator_blinker_period2() {
// Blinker vertical at x=0: (-1,0), (0,0), (1,0)
        GameOfLife life = new GameOfLife(List.of(
                new Position(-1,0), new Position(0,0), new Position(1,0)));
        life.step(); // becomes horizontal at y=0: (0,-1),(0,0),(0,1)
        assertTrue(life.getLive().containsAll(Set.of(
                new Position(0,-1), new Position(0,0), new Position(0,1))));
        assertEquals(3, life.getLive().size());
        life.step(); // back to vertical
        assertTrue(life.getLive().containsAll(Set.of(
                new Position(-1,0), new Position(0,0), new Position(1,0))));
        assertEquals(3, life.getLive().size());
    }

    @Test
    void glider_moves_diagonally() {
// Standard glider
        GameOfLife life = new GameOfLife(List.of(
                new Position(1, 0),
                new Position(2, 1),
                new Position(0, 2), new Position(1, 2), new Position(2, 2)
        ));
        life.step(4);
// After 4 steps, glider translated by (1,1)
        assertTrue(life.getLive().containsAll(Set.of(
                new Position(2, 1),
                new Position(3, 2),
                new Position(1, 3), new Position(2, 3), new Position(3, 3)
        )));
        assertEquals(5, life.getLive().size());
    }
}