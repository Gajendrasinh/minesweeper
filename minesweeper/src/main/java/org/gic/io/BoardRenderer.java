package org.gic.io;

import org.gic.domain.Cell;
import org.gic.domain.Position;

public final class BoardRenderer {

    public String render(org.gic.domain.Board board) {
        StringBuilder sb = new StringBuilder();
        int n = board.size();

        sb.append("  ");
        for (int c = 1; c <= n; c++) sb.append(c).append(c < 10 ? " " : " ");
        sb.append(System.lineSeparator());

        for (int r = 0; r < n; r++) {
            sb.append((char)('A' + r)).append(" ");
            for (int c = 0; c < n; c++) {
                Cell cell = board.cellAt(new Position(r, c));
                if (!cell.isRevealed()) {
                    sb.append("_ ");
                } else if (cell.isMine()) {
                    sb.append("* ");
                } else {
                    sb.append(cell.adjacentMines()).append(" ");
                }
            }
            sb.append(System.lineSeparator());
        }
        return sb.toString();
    }
}
