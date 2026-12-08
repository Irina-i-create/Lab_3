package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BeginStringFilterTest {
    @Test
    void apply() {
        BeginStringFilter f = new BeginStringFilter("ab");

        assertTrue(f.apply("abc"));
        assertTrue(f.apply("ab"));
        assertFalse(f.apply("a"));
        assertFalse(f.apply("cab"));
        assertFalse(f.apply("AB"));
        assertTrue(new BeginStringFilter("").apply("anything"));
    }

    @Test
    void invalidArguments() {
        assertThrows(NullPointerException.class, () -> new BeginStringFilter(null));
        assertThrows(NullPointerException.class, () -> new BeginStringFilter("a").apply(null));
    }

    @Test
    void getterEqualsHashCodeToString() {
        BeginStringFilter a = new BeginStringFilter("ab");

        assertEquals("ab", a.getPattern());
        assertEquals(new BeginStringFilter("ab"), a);
        assertEquals(a.hashCode(), new BeginStringFilter("ab").hashCode());
        assertNotEquals(new BeginStringFilter("ac"), a);
        assertNotEquals(null, a);
        assertEquals("BeginStringFilter{pattern='ab'}", a.toString());
    }
}
