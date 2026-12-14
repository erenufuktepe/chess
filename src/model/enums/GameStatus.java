package model.enums;

public enum GameStatus {
    IN_PROGRESS, CHECK, CHECKMATE, STALEMATE;

    public boolean isOver() {
        return this == CHECKMATE || this == STALEMATE;
    }
}
