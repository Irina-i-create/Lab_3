package org.example;
import java.util.Objects;

public class PackedWeightProduct extends WeightProduct implements Weightable {
    private final double mass;
    private final Packaging packaging;

    public PackedWeightProduct(WeightProduct product, double mass, Packaging packaging) {
        super(Objects.requireNonNull(product, "product must not be null").getName(), product.getDescription());
        this.mass = Validation.requireNonNegativeMass(mass, "Product mass");
        this.packaging = Objects.requireNonNull(packaging, "packaging must not be null");
    }

    public Packaging getPackaging() {
        return packaging;
    }

    @Override
    public double getNetMass() {
        return mass;
    }

    @Override
    public double getGrossMass() {
        return Validation.requireFiniteMass(packaging.getMass() + mass);
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        PackedWeightProduct p = (PackedWeightProduct) o;
        return Double.compare(mass, p.mass) == 0 && packaging.equals(p.packaging);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), mass, packaging);
    }

    @Override
    public String toString() {
        return "PackedWeightProduct{name='" + getName() + "', description='" + getDescription() + "', mass=" + mass + ", packaging=" + packaging + "}";
    }
}
