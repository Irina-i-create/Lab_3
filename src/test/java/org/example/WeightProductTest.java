package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class WeightProductTest {

    @Test
    void getters() {
        WeightProduct p = new WeightProduct("flour", "wheat flour");

        assertEquals("flour", p.getName());
        assertEquals("wheat flour", p.getDescription());
        assertInstanceOf(Product.class, p);
    }

    @Test
    void invalidArguments() {
        assertThrows(NullPointerException.class, () -> new WeightProduct(null, "d"));
        assertThrows(IllegalArgumentException.class, () -> new WeightProduct("n", " "));
    }

    @Test
    void equalsAndHashCode() {
        WeightProduct a = new WeightProduct("flour", "wheat");
        WeightProduct b = new WeightProduct("flour", "wheat");

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(new WeightProduct("flour", "rye"), a);
        assertNotEquals(new Product("flour", "wheat"), a);
    }

    @Test
    void toStringContainsClassNameAndFields() {
        assertEquals("WeightProduct{name='flour', description='wheat'}", new WeightProduct("flour", "wheat").toString());
    }
}
