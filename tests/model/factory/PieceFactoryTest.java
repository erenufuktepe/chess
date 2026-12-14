package model.factory;

import model.enums.PieceType;
import model.pieces.Piece;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PieceFactoryTest {

    @Test
    void createsEveryTypeInBothColors() {
        for (PieceType type : PieceType.values()) {
            Piece white = PieceFactory.createPiece(type, true);
            Piece black = PieceFactory.createPiece(type, false);
            assertEquals(type, white.getType());
            assertTrue(white.isWhite());
            assertFalse(black.isWhite());
            assertFalse(white.hasMoved());
        }
    }

    @Test
    void copyKeepsTypeColorAndMovedFlag() {
        Piece original = PieceFactory.createPiece(PieceType.ROOK, false).setHasMoved(true);
        Piece copy = original.copy();
        assertNotSame(original, copy);
        assertEquals(PieceType.ROOK, copy.getType());
        assertFalse(copy.isWhite());
        assertTrue(copy.hasMoved());
    }
}
