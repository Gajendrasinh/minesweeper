package org.gic.domain;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class Board {
    private final int size;
    private final Cell[][] grid;
    private final int mineCount;

    private Board(int size, int mineCount) {
        this.size = size;
        this.mineCount = mineCount;
        this.grid = new Cell[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) grid[r][c] = new Cell();
        }
    }

    public static Board create(int size, int mines, Random rnd) {
        if (size < 2) throw new IllegalArgumentException("Size must be >= 2");
        int max = (int) Math.floor(size * size * 0.35);
        if (mines < 1 || mines > Math.max(1, max)) {
            throw new IllegalArgumentException("Mines must be between 1 and " + Math.max(1, max));
        }
        Board b = new Board(size, mines);
        b.placeMines(rnd);
        b.computeAdjacencies();
        return b;
    }

    // Helper for tests
    public Board withMinesAt(Collection<Position> mines) {
        clearMines();
        for (Position p : mines) cellAt(p).setMine(true);
        computeAdjacencies();
        return this;
    }

    private void clearMines() {
        forEachCell((r, c) -> grid[r][c].setMine(false));
    }

    private void placeMines(Random rnd) {
        List<Position> all = new ArrayList<>();
        forEachCell((r, c) -> all.add(new Position(r, c)));
        Collections.shuffle(all, rnd);
        for (int i = 0; i < mineCount; i++) cellAt(all.get(i)).setMine(true);
    }

    private void computeAdjacencies() {
        forEachCell((r, c) -> {
            Position p = new Position(r, c);
            int count = neighborsOf(p).stream().mapToInt(n -> cellAt(n).isMine() ? 1 : 0).sum();
            grid[r][c].setAdjacentMines(count);
        });
    }

    public boolean isInside(Position p) {
        return p.row >= 0 && p.row < size && p.col >= 0 && p.col < size;
    }

    public Cell cellAt(Position p) { return grid[p.row][p.col]; }

    public int size() { return size; }

    public void revealAllMines() {
        forEachCell((r, c) -> { if (grid[r][c].isMine()) grid[r][c].reveal(); });
    }

    public boolean hasWon() {
        int revealed = 0, safe = 0;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!grid[r][c].isMine()) {
                    safe++;
                    if (grid[r][c].isRevealed()) revealed++;
                }
            }
        }
        return revealed == safe;
    }

    /** Reveals from a starting safe position; returns starting position's adjacent mine count. */
    public int revealCascadeFrom(Position start) {
        if (cellAt(start).isMine()) throw new IllegalStateException("start is a mine");
        Queue<Position> q = new ArrayDeque<>();
        Set<Position> seen = new HashSet<>();
        q.add(start);
        seen.add(start);

        while (!q.isEmpty()) {
            Position p = q.remove();
            Cell cell = cellAt(p);
            if (cell.isRevealed()) continue;
            cell.reveal();
            if (cell.adjacentMines() == 0) {
                for (Position n : neighborsOf(p)) {
                    if (!seen.contains(n) && !cellAt(n).isMine()) {
                        seen.add(n);
                        if (!cellAt(n).isRevealed()) q.add(n);
                    }
                }
            }
        }
        return cellAt(start).adjacentMines();
    }

    public List<Position> neighborsOf(Position p) {
        int[] d = {-1, 0, 1};
        List<Position> res = new ArrayList<>(8);
        for (int dr : d) for (int dc : d) {
            if (dr == 0 && dc == 0) continue;
            Position n = new Position(p.row + dr, p.col + dc);
            if (isInside(n)) res.add(n);
        }
        return res;
    }

    private void forEachCell(CellConsumer consumer) {
        for (int r = 0; r < size; r++)
            for (int c = 0; c < size; c++)
                consumer.accept(r, c);
    }

    @FunctionalInterface private interface CellConsumer { void accept(int r, int c); }
}
