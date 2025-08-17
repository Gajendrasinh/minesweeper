package org.gic;

import org.gic.domain.Position;
import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class WinLoseFlowTest {

    @Test
    void losingMoveRevealsMines() {
        Game g = new Game(3, 1, new Random(7));
        g.board().withMinesAt(Set.of(new Position(1,1)));
        String msg = g.reveal(new Position(1,1));
        assertTrue(msg.toLowerCase().contains("game over"));
        assertEquals(Game.Status.LOST, g.status());
        // mine should be revealed
        assertTrue(g.board().cellAt(new Position(1,1)).isRevealed());
    }

    @Test
    void winAfterAllSafeRevealed() {
        Game g = new Game(2, 1, new Random(123));
        g.board().withMinesAt(Set.of(new Position(0,0)));
        g.reveal(new Position(0,1));
        g.reveal(new Position(1,0));
        g.reveal(new Position(1,1));
        assertEquals(Game.Status.WON, g.status());
    }
}
