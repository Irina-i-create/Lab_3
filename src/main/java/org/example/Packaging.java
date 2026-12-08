package org.example;
import java.util.Objects;

public class Packaging {
    private final String name;
    private final double mass;

    public Packaging(String name, double mass) {
        this.name = Validation.requireNonBlank(name, "Packaging name");
        this.mass = Validation.requireNonNegativeMass(mass, "Packaging mass");
    }

    public String getName() {
        return name;
    }
    public double getMass() {
        return mass;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Packaging p = (Packaging) o;
        return Double.compare(mass, p.mass) == 0 && name.equals(p.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, mass);
    }

    @Override
    public String toString() {
        return "Packaging{name='" + name + "', mass=" + mass + "}";
    }
}
