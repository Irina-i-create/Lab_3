package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PackedWeightProductTest {
    private final WeightProduct flour = new WeightProduct("flour", "wheat flour");
    private final Packaging bag = new Packaging("bag", 0.1);

    @Test
    void inheritanceAndInterface() {
        PackedWeightProduct p = new PackedWeightProduct(flour, 2.0, bag);

        assertInstanceOf(WeightProduct.class, p);
        assertInstanceOf(Product.class, p);
        assertInstanceOf(Weightable.class, p);
    }

    @Test
    void gettersAndMasses() {
        PackedWeightProduct p = new PackedWeightProduct(flour, 2.0, bag);

        assertEquals("flour", p.getName());
        assertEquals("wheat flour", p.getDescription());
        assertEquals(bag, p.getPackaging());
        assertEquals(2.0, p.getNetMass(), 1e-9);
        assertEquals(2.1, p.getGrossMass(), 1e-9);
    }

    @Test
    void zeroMassAllowed() {
        PackedWeightProduct p = new PackedWeightProduct(flour, 0, bag);

        assertEquals(0.0, p.getNetMass());
        assertEquals(0.1, p.getGrossMass(), 1e-9);
    }

    @Test
    void invalidArguments() {
        assertThrows(NullPointerException.class, () -> new PackedWeightProduct(null, 1, bag));
        assertThrows(NullPointerException.class, () -> new PackedWeightProduct(flour, 1, null));
        assertThrows(IllegalArgumentException.class, () -> new PackedWeightProduct(flour, -1, bag));
        assertThrows(IllegalArgumentException.class, () -> new PackedWeightProduct(flour, Double.NaN, bag));
        assertThrows(IllegalArgumentException.class, () -> new PackedWeightProduct(flour, Double.POSITIVE_INFINITY, bag));
    }

    @Test
    void equalsAndHashCode() {
        PackedWeightProduct a = new PackedWeightProduct(flour, 1, bag);
        PackedWeightProduct b = new PackedWeightProduct(flour, 1, bag);

        assertEquals(a, a);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, new PackedWeightProduct(flour, 2, bag));
        assertNotEquals(a, new PackedWeightProduct(flour, 1, new Packaging("box", 0.1)));
        assertNotEquals(a, new PackedWeightProduct(new WeightProduct("rye", "rye flour"), 1, bag));
        assertNotEquals(a, flour);
        assertNotEquals(flour, a);
        assertNotEquals(null, a);
    }

    @Test
    void toStringContainsFields() {
        String s = new PackedWeightProduct(flour, 1, bag).toString();

        assertTrue(s.contains("PackedWeightProduct"));
        assertTrue(s.contains("flour"));
        assertTrue(s.contains("bag"));
    }
}
