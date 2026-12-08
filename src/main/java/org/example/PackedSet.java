package org.example;
import java.util.List;
import java.util.Objects;

public class PackedSet implements Weightable {
    private final String name;
    private final Packaging packaging;
    private final List<Weightable> items;

    public PackedSet(String name, Packaging packaging, Weightable... items) {
        this.name = Validation.requireNonBlank(name, "Set name");
        this.packaging = Objects.requireNonNull(packaging, "packaging must not be null");
        this.items = List.of(Objects.requireNonNull(items, "items must not be null"));
    }

    public Packaging getPackaging() {
        return packaging;
    }

    public List<Weightable> getItems() {
        return items;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getNetMass() {
        return Validation.sumGrossMass(items);
    }

    @Override
    public double getGrossMass() {
        return Validation.requireFiniteMass(packaging.getMass() + getNetMass());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PackedSet s = (PackedSet) o;
        return name.equals(s.name) && packaging.equals(s.packaging) && items.equals(s.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, packaging, items);
    }

    @Override
    public String toString() {
        return "PackedSet{name='" + name + "', packaging=" + packaging + ", items=" + items + "}";
    }
}
