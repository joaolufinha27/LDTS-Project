package pt.up.fe.ldts.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void testCoordinates() {
        Position p = new Position(10, 20);
        assertEquals(10, p.getX());
        assertEquals(20, p.getY());
    }

    @Test
    void testMovement() {
        Position p = new Position(10, 10);

        // testar direcoes
        assertEquals(new Position(9, 10), p.getLeft());
        assertEquals(new Position(11, 10), p.getRight());
        assertEquals(new Position(10, 9), p.getUp());
        assertEquals(new Position(10, 11), p.getDown());
    }

    @Test
    void testEqualsAndHashCode() {
        Position p1 = new Position(5, 5);
        Position p2 = new Position(5, 5);
        Position p3 = new Position(5, 6);

        // deve ser igual
        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());

        // deve ser diferente
        assertNotEquals(p1, p3);
        assertNotEquals(p1, null);
        assertNotEquals(p1, "String"); // comparar com outra classe
    }
}
