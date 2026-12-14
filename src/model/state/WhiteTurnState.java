package model.state;

public class WhiteTurnState implements GameState {
    @Override
    public boolean isWhiteTurn() {
        return true;
    }

    @Override
    public GameState next() {
        return new BlackTurnState();
    }
}
