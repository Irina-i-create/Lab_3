package org.example;

import java.util.List;
import java.util.Objects;

final class Validation {

    static String requireNonBlank(String value, String field) {
        Objects.requireNonNull(value, field + " must not be null");
        boolean onlySpaces = true;
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (!Character.isWhitespace(c) && !Character.isSpaceChar(c)) {
                onlySpaces = false;
                break;
            }
        }
        if (onlySpaces) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value;
    }

    static double requireNonNegativeMass(double mass, String field) {
        if (!Double.isFinite(mass) || mass < 0) {
            throw new IllegalArgumentException(field + " must be finite and non-negative: " + mass);
        }
        if (mass == 0) {
            return 0.0;
        } else {
            return mass;
        }
    }

    static double requireFiniteMass(double mass) {
        if (!Double.isFinite(mass)) {
            throw new ArithmeticException("Calculated mass must be finite: " + mass);
        }
        return mass;
    }

    static double sumGrossMass(List<Weightable> items) {
        double sum = 0;

        for (Weightable item : items) {
            sum += item.getGrossMass();
        }

        return requireFiniteMass(sum);
    }
}
