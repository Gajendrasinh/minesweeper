package org.gic.domain;


public final class Cell {
    private boolean mine;
    private boolean revealed;
    private int adjacentMines;

    public boolean isMine() { return mine; }
    public void setMine(boolean mine) { this.mine = mine; }
    public boolean isRevealed() { return revealed; }
    public void reveal() { this.revealed = true; }
    public int adjacentMines() { return adjacentMines; }
    public void setAdjacentMines(int n) { this.adjacentMines = n; }
}
