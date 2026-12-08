package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class EndStringFilterTest {
    @Test
    void apply() {
        EndStringFilter f = new EndStringFilter("bc");

        assertTrue(f.apply("abc"));
        assertTrue(f.apply("bc"));
        assertFalse(f.apply("c"));
        assertFalse(f.apply("bca"));
        assertFalse(f.apply("BC"));
        assertTrue(new EndStringFilter("").apply("anything"));
    }

    @Test
    void invalidArguments() {
        assertThrows(NullPointerException.class, () -> new EndStringFilter(null));
        assertThrows(NullPointerException.class, () -> new EndStringFilter("a").apply(null));
    }

    @Test
    void getterEqualsHashCodeToString() {
        EndStringFilter a = new EndStringFilter("bc");

        assertEquals("bc", a.getPattern());
        assertEquals(new EndStringFilter("bc"), a);
        assertEquals(a.hashCode(), new EndStringFilter("bc").hashCode());
        assertNotEquals(new EndStringFilter("bd"), a);
        assertNotEquals(null, a);
        assertEquals("EndStringFilter{pattern='bc'}", a.toString());
    }
}
