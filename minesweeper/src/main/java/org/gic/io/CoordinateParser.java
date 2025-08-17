package org.gic.io;

import org.gic.domain.Position;

public final class CoordinateParser {

    /**
     * Parses inputs like "A1", "b12", " D4 " into 0-based Position.
     * Returns null if invalid.
     */
    public Position parse(String token, int size) {
        if (token == null) return null;
        String t = token.trim().toUpperCase();
        if (t.equals("Q")) return null;
        if (t.length() < 2) return null;
        char rowChar = t.charAt(0);
        if (rowChar < 'A' || rowChar >= 'A' + size) return null;
        String colPart = t.substring(1);
        if (!colPart.matches("\\d+")) return null;
        int col = Integer.parseInt(colPart);
        if (col < 1 || col > size) return null;
        int row = rowChar - 'A';
        return new Position(row, col - 1);
    }
}
