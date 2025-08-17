package org.gic;

import org.gic.domain.Board;
import org.gic.domain.Position;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    @Test
    void adjacencyCountsWork() {
        Board b = Board.create(3, 1, new Random(42));
        // Force mines at center
        b.withMinesAt(Set.of(new Position(1,1)));
        // corners have 1 adjacent
        assertEquals(1, b.cellAt(new Position(0,0)).adjacentMines());
        assertEquals(1, b.cellAt(new Position(0,2)).adjacentMines());
        assertEquals(1, b.cellAt(new Position(2,0)).adjacentMines());
        assertEquals(1, b.cellAt(new Position(2,2)).adjacentMines());
        // center is mine
        assertTrue(b.cellAt(new Position(1,1)).isMine());
    }

    @Test
    void revealCascadeOpensZerosAndFrontier() {
        Board b = Board.create(4, 1, new Random(123));
        // Place mine at (0,0) to create a large zero region elsewhere
        b.withMinesAt(Set.of(new Position(0,0)));

        int count = b.revealCascadeFrom(new Position(3,3)); // far corner
        assertEquals(0, count);
        // A zero region should reveal multiple cells
        int revealed = 0;
        for (int r=0;r<4;r++) for (int c=0;c<4;c++)
            if (b.cellAt(new Position(r,c)).isRevealed()) revealed++;
        assertTrue(revealed > 5);
    }

    @Test
    void hasWonAfterRevealingAllSafeCells() {
        Board b = Board.create(2, 1, new Random(1));
        // Force mine at (0,0)
        b.withMinesAt(Set.of(new Position(0,0)));
        assertFalse(b.hasWon());
        b.revealCascadeFrom(new Position(0,1));
        b.revealCascadeFrom(new Position(1,0));
        b.revealCascadeFrom(new Position(1,1));
        assertTrue(b.hasWon());
    }

    @Test
    void neighborsWithinBounds() {
        Board b = Board.create(3, 1, new Random(1));
        List<Position> ns = b.neighborsOf(new Position(0,0));
        assertEquals(3, ns.size()); // top-left corner
    }
}
