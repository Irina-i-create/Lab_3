package org.example;
import java.util.Objects;

public class PackedPieceProduct extends PieceProduct implements Weightable {
    private final int count;
    private final Packaging packaging;

    public PackedPieceProduct(PieceProduct product, int count, Packaging packaging) {
        super(Objects.requireNonNull(product, "product must not be null").getName(), product.getDescription(), product.getPieceWeight());
        if (count < 0) {
            throw new IllegalArgumentException("Count must not be negative: " + count);
        }
        this.count = count;
        this.packaging = Objects.requireNonNull(packaging, "packaging must not be null");
    }

    public Packaging getPackaging() {
        return packaging;
    }
    public int getCount() {
        return count;
    }

    @Override
    public double getNetMass() {
        return Validation.requireFiniteMass(count * getPieceWeight());
    }

    @Override
    public double getGrossMass() {
        return Validation.requireFiniteMass(packaging.getMass() + getNetMass());
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        PackedPieceProduct p = (PackedPieceProduct) o;
        return count == p.count && packaging.equals(p.packaging);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), count, packaging);
    }

    @Override
    public String toString() {
        return "PackedPieceProduct{name='" + getName() + "', description='" + getDescription() + "', pieceWeight=" + getPieceWeight() + ", count=" + count + ", packaging=" + packaging + "}";
    }
}
