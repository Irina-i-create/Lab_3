package org.example;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class BatchTest {
    private final Packaging box = new Packaging("box", 0.5);
    private final Packaging bag = new Packaging("bag", 0.1);
    private final PackedWeightProduct flour = new PackedWeightProduct(new WeightProduct("flour", "wheat flour"), 2.0, bag);
    private final PackedPieceProduct eggs = new PackedPieceProduct(new PieceProduct("egg", "chicken egg", 0.06), 10, box);

    @Test
    void gettersAndMass() {
        Batch batch = new Batch("delivery", flour, eggs);

        assertEquals("delivery", batch.getDescription());
        assertEquals(List.of(flour, eggs), batch.getItems());
        assertEquals(3.2, batch.getMass(), 1e-9);
    }

    @Test
    void emptyBatch() {
        assertEquals(0.0, new Batch("empty").getMass());
    }

    @Test
    void batchWithSets() {
        PackedSet set = new PackedSet("gift", box, flour, eggs);

        assertEquals(3.7 + 2.1, new Batch("b", set, flour).getMass(), 1e-9);
    }

    @Test
    void invalidArguments() {
        assertThrows(NullPointerException.class, () -> new Batch(null));
        assertThrows(IllegalArgumentException.class, () -> new Batch(" "));
        assertThrows(NullPointerException.class, () -> new Batch("b", (Weightable[]) null));
        assertThrows(NullPointerException.class, () -> new Batch("b", (Weightable) null));
    }

    @Test
    void itemsAreImmutable() {
        Batch batch = new Batch("b", flour);

        assertThrows(UnsupportedOperationException.class, () -> batch.getItems().add(eggs));
    }

    @Test
    void equalsAndHashCode() {
        Batch a = new Batch("b", flour, eggs);
        Batch b = new Batch("b", flour, eggs);

        assertEquals(a, a);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, new Batch("c", flour, eggs));
        assertNotEquals(a, new Batch("b", flour));
        assertNotEquals(null, a);
    }

    @Test
    void toStringContainsFields() {
        String s = new Batch("delivery", flour).toString();
        assertTrue(s.contains("Batch"));
        assertTrue(s.contains("delivery"));
        assertTrue(s.contains("flour"));
    }
}
