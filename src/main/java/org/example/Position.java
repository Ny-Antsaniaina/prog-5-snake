package org.example;

public class Position {
    public int row;
    public int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public Position copy() {
        return new Position(row, col);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Position)) return false;
        Position p = (Position) obj;
        return p.row == row && p.col == col;
    }

    @Override
    public int hashCode() {
        return row * 1000 + col;
    }
}
