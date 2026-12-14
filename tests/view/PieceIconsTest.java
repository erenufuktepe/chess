package view;

import model.enums.PieceType;
import model.factory.PieceFactory;
import model.pieces.Piece;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

class PieceIconsTest {

    @Test
    void loadsAnIconForEveryPiece() {
        PieceIcons icons = new PieceIcons(Square.SIZE);
        for (PieceType type : PieceType.values()) {
            for (boolean white : new boolean[]{true, false}) {
                Icon icon = icons.iconFor(PieceFactory.createPiece(type, white));
                assertEquals(Square.SIZE, icon.getIconWidth(), type + " white=" + white);
            }
        }
    }

    @Test
    void reusesCachedIcon() {
        PieceIcons icons = new PieceIcons(Square.SIZE);
        Piece pawn = PieceFactory.createPiece(PieceType.PAWN, true);
        assertSame(icons.iconFor(pawn), icons.iconFor(pawn.copy()));
    }
}
