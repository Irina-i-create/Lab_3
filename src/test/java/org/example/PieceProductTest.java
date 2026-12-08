package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PieceProductTest {
    @Test
    void getters() {
        PieceProduct p = new PieceProduct("egg", "chicken egg", 0.06);

        assertEquals("egg", p.getName());
        assertEquals("chicken egg", p.getDescription());
        assertEquals(0.06, p.getPieceWeight());
        assertInstanceOf(Product.class, p);
    }

    @Test
    void invalidArguments() {
        assertThrows(NullPointerException.class, () -> new PieceProduct(null, "d", 1));
        assertThrows(NullPointerException.class, () -> new PieceProduct("n", null, 1));
        assertThrows(IllegalArgumentException.class, () -> new PieceProduct("", "d", 1));
        assertThrows(IllegalArgumentException.class, () -> new PieceProduct("n", " ", 1));
        assertThrows(IllegalArgumentException.class, () -> new PieceProduct(" ", "d", 1));
        assertThrows(IllegalArgumentException.class, () -> new PieceProduct("n", "d", 0));
        assertThrows(IllegalArgumentException.class, () -> new PieceProduct("n", "d", -0.1));
        assertThrows(IllegalArgumentException.class, () -> new PieceProduct("n", "d", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new PieceProduct("n", "d", Double.POSITIVE_INFINITY));
        assertThrows(IllegalArgumentException.class, () -> new PieceProduct("n", "d", Double.NEGATIVE_INFINITY));
    }

    @Test
    void stringsWithSpacesInsideAreValid() {
        PieceProduct p = new PieceProduct("chicken egg", "large white egg", 0.06);

        assertEquals("chicken egg", p.getName());
        assertEquals("large white egg", p.getDescription());
    }

    @Test
    void equalsAndHashCode() {
        PieceProduct a = new PieceProduct("egg", "chicken", 0.06);
        PieceProduct b = new PieceProduct("egg", "chicken", 0.06);

        assertEquals(a, a);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(new PieceProduct("egg", "chicken", 0.07), a);
        assertNotEquals(new PieceProduct("egg", "quail", 0.06), a);
        assertNotEquals(new PieceProduct("bread", "chicken", 0.06), a);
        assertNotEquals(new Product("egg", "chicken"), a);
        assertNotEquals(null, a);
    }

    @Test
    void toStringContainsFields() {
        assertEquals("PieceProduct{name='egg', description='chicken', pieceWeight=0.06}",
                new PieceProduct("egg", "chicken", 0.06).toString());
    }
}
