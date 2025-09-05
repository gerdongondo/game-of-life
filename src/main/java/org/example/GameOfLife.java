package org.example;

import java.util.*;

/**
 * Conway's Game of Life on an effectively infinite grid using a sparse set of live cells.
 */

public class GameOfLife {
    private static final int[] DELTAS = {-1, 0, 1};

    private Set<Position> live; // current generation live cells

    public GameOfLife() {
        this.live = new HashSet<>();
    }

    public GameOfLife(Collection<Position> initial) {
        this();
        this.live.addAll(initial);
    }

    /** Returns an unmodifiable view of the current live set. */
    public Set<Position> getLive() {
        return Collections.unmodifiableSet(live);
    }

    /** Clears and sets the live cells from a collection. */
    public void setLive(Collection<Position> cells) {
        this.live = new HashSet<>(cells);
    }

    /** Advance one generation according to Conway's rules. */
    public void step() {
        Map<Position, Integer> neighborCounts = new HashMap<>();

        for (Position p : live) {
            for (int dx : DELTAS) {
                for (int dy : DELTAS) {
                    if (dx == 0 && dy == 0) continue;
                    Position n = p.translate(dx, dy);
                    neighborCounts.merge(n, 1, Integer::sum);
                }
            }
        }

        Set<Position> next = new HashSet<>();
        for (Map.Entry<Position, Integer> e : neighborCounts.entrySet()) {
            Position cell = e.getKey();
            int count = e.getValue();
            if (count == 3 || (count == 2 && live.contains(cell))) {
                next.add(cell);
            }
        }
// Note: cells with exactly 2 neighbors survive only if they were alive; handled above.
        this.live = next;
    }

    /** Advance n generations (n >= 0). */
    public void step(int n) {
        for (int i = 0; i < n; i++) step();
    }

    /**
     * Render a window of the infinite board for visualization.
     * (x in [minX, maxX], y in [minY, maxY])
     */
    public String renderWindow(int minX, int maxX, int minY, int maxY) {
        StringBuilder sb = new StringBuilder();
        for (int y = maxY; y >= minY; y--) {
            for (int x = minX; x <= maxX; x++) {
                sb.append(live.contains(new Position(x, y)) ? '█' : ' ');
            }
            if (y > minY) sb.append('\n');
        }
        return sb.toString();
    }
}
