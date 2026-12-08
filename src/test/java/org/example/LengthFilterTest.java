package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class LengthFilterTest {
    @Test
    void apply() {
        LengthFilter f = new LengthFilter(3);

        assertTrue(f.apply("abc"));
        assertTrue(f.apply("abcd"));
        assertFalse(f.apply("ab"));
        assertFalse(f.apply(""));
        assertTrue(new LengthFilter(0).apply(""));
    }

    @Test
    void invalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> new LengthFilter(-1));
        assertThrows(NullPointerException.class, () -> new LengthFilter(1).apply(null));
    }

    @Test
    void getterEqualsHashCodeToString() {
        LengthFilter a = new LengthFilter(3);

        assertEquals(3, a.getMinLength());
        assertEquals(new LengthFilter(3), a);
        assertEquals(a.hashCode(), new LengthFilter(3).hashCode());
        assertNotEquals(new LengthFilter(4), a);
        assertNotEquals(null, a);
        assertEquals("LengthFilter{minLength=3}", a.toString());
    }
}
