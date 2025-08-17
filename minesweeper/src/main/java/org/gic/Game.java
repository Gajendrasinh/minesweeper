package org.gic;

import org.gic.domain.Board;
import org.gic.domain.Position;

import java.util.Optional;
import java.util.Random;

public final class Game {
    public enum Status { IN_PROGRESS, WON, LOST }

    private final Board board;
    private Status status = Status.IN_PROGRESS;

    public Game(int size, int mines, Random random) {
        this.board = Board.create(size, mines, random);
    }

    public Board board() { return board; }
    public Status status() { return status; }

    public String reveal(Position pos) {
        if (status != Status.IN_PROGRESS) {
            return "Game already finished.";
        }
        if (!board.isInside(pos)) {
            return "Invalid move: out of bounds.";
        }
        if (board.cellAt(pos).isRevealed()) {
            return "Already revealed.";
        }

        if (board.cellAt(pos).isMine()) {
            board.revealAllMines();
            status = Status.LOST;
            return "Oh no, you detonated a mine! Game over.";
        }

        int count = board.revealCascadeFrom(pos);
        if (board.hasWon()) {
            status = Status.WON;
        }
        return "This square contains " + count + " adjacent mine" + (count == 1 ? "." : "s.");
    }
}
