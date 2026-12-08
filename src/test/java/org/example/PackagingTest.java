
package org.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PackagingTest {

    @Test
    void getters() {
        Packaging p = new Packaging("box", 0.5);

        assertEquals("box", p.getName());
        assertEquals(0.5, p.getMass(), 1e-9);
    }

    @Test
    void zeroMassAllowedAndNegativeZeroNormalized() {
        assertEquals(0.0, new Packaging("a", 0).getMass());
        assertEquals(new Packaging("a", 0.0), new Packaging("a", -0.0));
    }

    @Test
    void invalidArguments() {
        assertThrows(NullPointerException.class, () -> new Packaging(null, 1));

        assertThrows(IllegalArgumentException.class, () -> new Packaging("", 1));
        assertThrows(IllegalArgumentException.class, () -> new Packaging("  \t", 1));
        assertThrows(IllegalArgumentException.class, () -> new Packaging("\u00A0", 1));

        assertThrows(IllegalArgumentException.class, () -> new Packaging("a", -1));
        assertThrows(IllegalArgumentException.class, () -> new Packaging("a", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Packaging("a", Double.POSITIVE_INFINITY));
        assertThrows(IllegalArgumentException.class, () -> new Packaging("a", Double.NEGATIVE_INFINITY));
    }

    @Test
    void nameWithSpacesInsideIsValid() {
        Packaging p = new Packaging("cardboard box", 0.5);

        assertEquals("cardboard box", p.getName());
    }

    @Test
    void equalsAndHashCode() {
        Packaging a = new Packaging("box", 0.5);
        Packaging b = new Packaging("box", 0.5);

        assertEquals(a, a);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());

        assertNotEquals(new Packaging("bag", 0.5), a);
        assertNotEquals(new Packaging("box", 0.6), a);
        assertNotEquals(null, a);
    }

    @Test
    void toStringContainsFields() {
        assertEquals(
                "Packaging{name='box', mass=0.5}",
                new Packaging("box", 0.5).toString()
        );
    }
}
