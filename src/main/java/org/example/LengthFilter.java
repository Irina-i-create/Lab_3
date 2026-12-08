package org.example;
import java.util.Objects;
public class LengthFilter implements Filter {
    private final int minLength;

    public LengthFilter(int minLength) {
        if (minLength < 0) {
            throw new IllegalArgumentException("minLength must not be negative: " + minLength);
        }
        this.minLength = minLength;
    }

    public int getMinLength() {
        return minLength;
    }

    @Override
    public boolean apply(String str) {
        Objects.requireNonNull(str, "str must not be null");
        return str.length() >= minLength;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return minLength == ((LengthFilter) o).minLength;
    }

    @Override
    public int hashCode() {
        return Objects.hash(minLength);
    }

    @Override
    public String toString() {
        return "LengthFilter{minLength=" + minLength + "}";
    }
}
