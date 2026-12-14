package model.state;

public class BlackTurnState implements GameState {
    @Override
    public boolean isWhiteTurn() {
        return false;
    }

    @Override
    public GameState next() {
        return new WhiteTurnState();
    }
}
