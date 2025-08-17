package org.gic;

import org.gic.domain.Position;
import org.gic.io.CoordinateParser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CoordinateParserTest {
    @Test
    public void parsesValid() {
        CoordinateParser p = new CoordinateParser();
        Position pos = p.parse("B3", 5);
        assertNotNull(pos);
        assertEquals(1, pos.row);
        assertEquals(2, pos.col);
    }

    @Test
    public void rejectsInvalid() {
        CoordinateParser p = new CoordinateParser();
        assertNull(p.parse("Z9", 5));
        assertNull(p.parse("A0", 5));
        assertNull(p.parse("A", 5));
        assertNull(p.parse("11", 5));
        assertNull(p.parse("", 5));
    }
}
