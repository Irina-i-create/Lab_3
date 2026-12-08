package org.example;
import java.util.Objects;

public class EndStringFilter implements Filter {
    private final String pattern;

    public EndStringFilter(String pattern) {
        this.pattern = Objects.requireNonNull(pattern, "pattern must not be null");
    }

    public String getPattern() {
        return pattern;
    }

    @Override
    public boolean apply(String str) {
        Objects.requireNonNull(str, "str must not be null");
        return str.endsWith(pattern);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return pattern.equals(((EndStringFilter) o).pattern);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pattern);
    }

    @Override
    public String toString() {
        return "EndStringFilter{pattern='" + pattern + "'}";
    }
}
