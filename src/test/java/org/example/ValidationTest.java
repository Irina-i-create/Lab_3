package org.example;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationTest {

    @Test
    void requireNonBlank() {
        assertEquals("a", Validation.requireNonBlank("a", "f"));
        assertEquals(" a ", Validation.requireNonBlank(" a ", "f"));

        assertThrows(NullPointerException.class, () -> Validation.requireNonBlank(null, "f"));
        assertThrows(IllegalArgumentException.class, () -> Validation.requireNonBlank("", "f"));
        assertThrows(IllegalArgumentException.class, () -> Validation.requireNonBlank(" \n\t", "f"));
        assertThrows(IllegalArgumentException.class, () -> Validation.requireNonBlank("\u2003", "f"));
    }

    @Test
    void requireNonNegativeMass() {
        assertEquals(1.5, Validation.requireNonNegativeMass(1.5, "m"));
        assertEquals(0.0, Validation.requireNonNegativeMass(0.0, "m"));
        assertEquals(0.0, Validation.requireNonNegativeMass(-0.0, "m"));

        assertThrows(IllegalArgumentException.class, () -> Validation.requireNonNegativeMass(-0.1, "m"));
        assertThrows(IllegalArgumentException.class, () -> Validation.requireNonNegativeMass(Double.NaN, "m"));
        assertThrows(IllegalArgumentException.class, () -> Validation.requireNonNegativeMass(Double.POSITIVE_INFINITY, "m"));
        assertThrows(IllegalArgumentException.class, () -> Validation.requireNonNegativeMass(Double.NEGATIVE_INFINITY, "m"));
    }

    @Test
    void requireFiniteMass() {
        assertEquals(2.0, Validation.requireFiniteMass(2.0));
        assertEquals(0.0, Validation.requireFiniteMass(0.0));

        assertThrows(ArithmeticException.class, () -> Validation.requireFiniteMass(Double.NaN));
        assertThrows(ArithmeticException.class, () -> Validation.requireFiniteMass(Double.POSITIVE_INFINITY));
        assertThrows(ArithmeticException.class, () -> Validation.requireFiniteMass(Double.NEGATIVE_INFINITY));
    }

    @Test
    void sumGrossMass() {
        Packaging bag = new Packaging("bag", 0.1);

        PackedWeightProduct a = new PackedWeightProduct(new WeightProduct("a", "d"), 1, bag);
        PackedWeightProduct b = new PackedWeightProduct(new WeightProduct("b", "d"), 2, bag);

        assertEquals(3.2, Validation.sumGrossMass(List.of(a, b)), 1e-9);
        assertEquals(0.0, Validation.sumGrossMass(List.of()));

        Packaging huge = new Packaging("huge", Double.MAX_VALUE);
        PackedWeightProduct c = new PackedWeightProduct(new WeightProduct("c", "d"), 0, huge);
        PackedWeightProduct d = new PackedWeightProduct(new WeightProduct("d", "d"), 0, huge);
        assertThrows(ArithmeticException.class, () -> Validation.sumGrossMass(List.of(c, d)));
    }
}
