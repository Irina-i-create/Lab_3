package org.example;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class PackedSetTest {

    private final Packaging box = new Packaging("box", 0.5);
    private final Packaging bag = new Packaging("bag", 0.1);
    private final PackedWeightProduct flour = new PackedWeightProduct(new WeightProduct("flour", "wheat flour"), 2.0, bag);
    private final PackedPieceProduct eggs = new PackedPieceProduct(new PieceProduct("egg", "chicken egg", 0.06), 10, box);

    @Test
    void implementsWeightable() {
        assertInstanceOf(Weightable.class, new PackedSet("gift", box, flour));
    }

    @Test
    void gettersAndMasses() {
        PackedSet set = new PackedSet("gift", box, flour, eggs);

        assertEquals("gift", set.getName());
        assertEquals(box, set.getPackaging());
        assertEquals(List.of(flour, eggs), set.getItems());
        assertEquals(3.2, set.getNetMass(), 1e-9);
        assertEquals(3.7, set.getGrossMass(), 1e-9);
    }

    @Test
    void emptySet() {
        PackedSet set = new PackedSet("empty", box);

        assertEquals(0.0, set.getNetMass(), 1e-9);
        assertEquals(0.5, set.getGrossMass(), 1e-9);
    }

    @Test
    void nestedSets() {
        PackedSet inner = new PackedSet("inner", bag, flour);
        PackedSet outer = new PackedSet("outer", box, inner, eggs);

        assertEquals(3.3, outer.getNetMass(), 1e-9);
        assertEquals(3.8, outer.getGrossMass(), 1e-9);
    }

    @Test
    void invalidArguments() {
        assertThrows(NullPointerException.class, () -> new PackedSet(null, box));
        assertThrows(IllegalArgumentException.class, () -> new PackedSet(" ", box));
        assertThrows(NullPointerException.class, () -> new PackedSet("s", null));
        assertThrows(NullPointerException.class, () -> new PackedSet("s", box, (Weightable[]) null));
        assertThrows(NullPointerException.class, () -> new PackedSet("s", box, (Weightable) null));
    }

    @Test
    void itemsAreImmutable() {
        PackedSet set = new PackedSet("s", box, flour);
        assertThrows(UnsupportedOperationException.class, () -> set.getItems().add(eggs));
    }

    @Test
    void massOverflowThrows() {
        Packaging huge = new Packaging("huge", Double.MAX_VALUE);

        PackedSet first = new PackedSet("first", huge);
        PackedSet second = new PackedSet("second", huge);
        PackedSet outer = new PackedSet("outer", box, first, second);
        assertThrows(ArithmeticException.class, outer::getNetMass);
    }

    @Test
    void equalsAndHashCode() {
        PackedSet a = new PackedSet("gift", box, flour, eggs);
        PackedSet b = new PackedSet("gift", box, flour, eggs);

        assertEquals(a, a);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());

        assertNotEquals(a, new PackedSet("other", box, flour, eggs));
        assertNotEquals(a, new PackedSet("gift", bag, flour, eggs));
        assertNotEquals(a, new PackedSet("gift", box, flour));
        assertNotEquals(a, new PackedSet("gift", box, eggs, flour));

        assertNotEquals(null, a);
    }

    @Test
    void toStringContainsFields() {
        String s = new PackedSet("gift", box, flour).toString();

        assertTrue(s.contains("PackedSet"));
        assertTrue(s.contains("gift"));
        assertTrue(s.contains("flour"));
        assertTrue(s.contains("box"));
    }
}
