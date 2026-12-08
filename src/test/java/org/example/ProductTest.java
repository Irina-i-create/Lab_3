package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ProductTest {

    @Test
    void getters() {
        Product p = new Product("milk", "fresh milk");

        assertEquals("milk", p.getName());
        assertEquals("fresh milk", p.getDescription());
    }

    @Test
    void invalidArguments() {
        assertThrows(NullPointerException.class, () -> new Product(null, "d"));
        assertThrows(NullPointerException.class, () -> new Product("n", null));
        assertThrows(IllegalArgumentException.class, () -> new Product(" ", "d"));
        assertThrows(IllegalArgumentException.class, () -> new Product("n", ""));
    }

    @Test
    void stringsWithSpacesInsideAreValid() {
        Product p = new Product("fresh milk", "very tasty milk");
        assertEquals("fresh milk", p.getName());
        assertEquals("very tasty milk", p.getDescription());
    }

    @Test
    void equalsAndHashCode() {
        Product a = new Product("milk", "fresh");
        Product b = new Product("milk", "fresh");

        assertEquals(a, a);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(new Product("kefir", "fresh"), a);
        assertNotEquals(new Product("milk", "old"), a);
        assertNotEquals(null, a);
        assertNotEquals(new WeightProduct("milk", "fresh"), a);
    }

    @Test
    void toStringContainsFields() {
        assertEquals("Product{name='milk', description='fresh'}", new Product("milk", "fresh").toString());
    }
}
