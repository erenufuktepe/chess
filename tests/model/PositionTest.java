package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void equalPositionsAreEqualAndHashAlike() {
        assertEquals(new Position(3, 4), new Position(3, 4));
        assertEquals(new Position(3, 4).hashCode(), new Position(3, 4).hashCode());
        assertNotEquals(new Position(3, 4), new Position(4, 3));
    }

    @Test
    void offsetReturnsNewPositionWithoutChangingOriginal() {
        Position origin = new Position(3, 4);
        assertEquals(new Position(1, 5), origin.offset(-2, 1));
        assertEquals(new Position(3, 4), origin);
    }

    @Test
    void isOnBoardChecksAllEdges() {
        assertTrue(new Position(0, 0).isOnBoard());
        assertTrue(new Position(7, 7).isOnBoard());
        assertFalse(new Position(-1, 0).isOnBoard());
        assertFalse(new Position(0, 8).isOnBoard());
    }
}
