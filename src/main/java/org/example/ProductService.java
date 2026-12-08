package org.example;
import java.util.Objects;

public class ProductService {

    public int countByFilter(Batch batch, Filter filter) {
        Objects.requireNonNull(batch, "batch must not be null");
        Objects.requireNonNull(filter, "filter must not be null");
        int count = 0;
        for (Weightable item : batch.getItems()) {
            if (filter.apply(item.getName())) {
                count++;
            }
        }
        return count;
    }

    public int countByFilterDeep(Batch batch, Filter filter) {
        Objects.requireNonNull(batch, "batch must not be null");
        Objects.requireNonNull(filter, "filter must not be null");
        int count = 0;
        for (Weightable item : batch.getItems()) {
            if (filter.apply(item.getName()) || (item instanceof PackedSet set && containsMatch(set, filter))) {
                count++;
            }
        }
        return count;
    }

    private boolean containsMatch(PackedSet set, Filter filter) {
        for (Weightable child : set.getItems()) {
            if (filter.apply(child.getName())) {
                return true;
            }
            if (child instanceof PackedSet nested && containsMatch(nested, filter)) {
                return true;
            }
        }
        return false;
    }

    public boolean checkAllWeighted(Batch batch) {
        Objects.requireNonNull(batch, "batch must not be null");
        for (Weightable item : batch.getItems()) {
            if (!(item instanceof PackedWeightProduct)) {
                return false;
            }
        }
        return true;
    }
}