package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PackedPieceProductTest {
    private final PieceProduct egg = new PieceProduct("egg", "chicken egg", 0.06);
    private final Packaging box = new Packaging("box", 0.5);

    @Test
    void inheritanceAndInterface() {
        PackedPieceProduct p = new PackedPieceProduct(egg, 10, box);

        assertInstanceOf(PieceProduct.class, p);
        assertInstanceOf(Product.class, p);
        assertInstanceOf(Weightable.class, p);
    }

    @Test
    void gettersAndMasses() {
        PackedPieceProduct p = new PackedPieceProduct(egg, 10, box);

        assertEquals("egg", p.getName());
        assertEquals("chicken egg", p.getDescription());
        assertEquals(0.06, p.getPieceWeight());
        assertEquals(10, p.getCount());
        assertEquals(box, p.getPackaging());
        assertEquals(0.6, p.getNetMass());
        assertEquals(1.1, p.getGrossMass());
    }

    @Test
    void zeroCountAllowed() {
        PackedPieceProduct p = new PackedPieceProduct(egg, 0, box);

        assertEquals(0.0, p.getNetMass());
        assertEquals(0.5, p.getGrossMass());
    }

    @Test
    void invalidArguments() {
        assertThrows(NullPointerException.class, () -> new PackedPieceProduct(null, 1, box));
        assertThrows(NullPointerException.class, () -> new PackedPieceProduct(egg, 1, null));
        assertThrows(IllegalArgumentException.class, () -> new PackedPieceProduct(egg, -1, box));
    }

    @Test
    void equalsAndHashCode() {
        PackedPieceProduct a = new PackedPieceProduct(egg, 3, box);
        PackedPieceProduct b = new PackedPieceProduct(egg, 3, box);

        assertEquals(a, a);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, new PackedPieceProduct(egg, 4, box));
        assertNotEquals(a, new PackedPieceProduct(egg, 3, new Packaging("bag", 0.5)));
        assertNotEquals(a, new PackedPieceProduct(new PieceProduct("egg", "chicken egg", 0.07), 3, box));
        assertNotEquals(a, egg);
        assertNotEquals(egg, a);
        assertNotEquals(null, a);
    }

    @Test
    void toStringContainsFields() {
        String s = new PackedPieceProduct(egg, 3, box).toString();
        assertTrue(s.contains("PackedPieceProduct"));
        assertTrue(s.contains("egg"));
        assertTrue(s.contains("count=3"));
        assertTrue(s.contains("box"));
    }
}
