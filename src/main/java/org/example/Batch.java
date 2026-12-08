package org.example;
import java.util.List;
import java.util.Objects;

public class Batch {
    private final String description;
    private final List<Weightable> items;

    public Batch(String description, Weightable... items) {
        this.description = Validation.requireNonBlank(description, "Batch description");
        this.items = List.of(Objects.requireNonNull(items, "items must not be null"));
    }

    public String getDescription() {
        return description;
    }

    public List<Weightable> getItems() {
        return items;
    }

    public double getMass() {
        return Validation.sumGrossMass(items);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Batch b = (Batch) o;
        return description.equals(b.description) && items.equals(b.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, items);
    }

    @Override
    public String toString() {
        return "Batch{description='" + description + "', items=" + items + "}";
    }
}
