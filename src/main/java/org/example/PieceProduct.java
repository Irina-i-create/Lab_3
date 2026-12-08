package org.example;
import java.util.Objects;

public class PieceProduct extends Product {
    private final double pieceWeight;
    public PieceProduct(String name, String description, double pieceWeight) {
        super(name, description);
        if (!Double.isFinite(pieceWeight) || pieceWeight <= 0) {
            throw new IllegalArgumentException("Piece weight must be finite and positive: " + pieceWeight);
        }
        this.pieceWeight = pieceWeight;
    }

    public double getPieceWeight() {
        return pieceWeight;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        return Double.compare(pieceWeight, ((PieceProduct) o).pieceWeight) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), pieceWeight);
    }

    @Override
    public String toString() {
        return "PieceProduct{name='" + getName() + "', description='" + getDescription() + "', pieceWeight=" + pieceWeight + "}";
    }
}
