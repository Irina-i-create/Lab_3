package org.example;
import java.util.Objects;

public class Product {
    private final String name;
    private final String description;

    public Product(String name, String description) {
        this.name = Validation.requireNonBlank(name, "Product name");
        this.description = Validation.requireNonBlank(description, "Product description");
    }

    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product p = (Product) o;
        return name.equals(p.name) && description.equals(p.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', description='" + description + "'}";
    }
}
