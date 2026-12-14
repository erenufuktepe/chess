package model;

import java.util.Objects;

public final class Position {
    public static final int BOARD_SIZE = 8;

    private final int row;
    private final int column;

    public Position(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return this.row;
    }

    public int getColumn() {
        return this.column;
    }

    public Position offset(int rowDelta, int columnDelta) {
        return new Position(row + rowDelta, column + columnDelta);
    }

    public boolean isOnBoard() {
        return row >= 0 && row < BOARD_SIZE && column >= 0 && column < BOARD_SIZE;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Position position && position.row == row && position.column == column;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }

    @Override
    public String toString() {
        return "(" + row + ", " + column + ")";
    }
}
