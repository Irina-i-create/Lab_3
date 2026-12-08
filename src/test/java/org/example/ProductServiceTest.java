package org.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ProductServiceTest {
    private final ProductService service = new ProductService();
    private final Packaging pack = new Packaging("pack", 0.1);
    private PackedWeightProduct weighted(String name) {
        return new PackedWeightProduct(new WeightProduct(name, "desc"), 1, pack);
    }
    private PackedPieceProduct pieces(String name) {
        return new PackedPieceProduct(new PieceProduct(name, "desc", 0.1), 2, pack);
    }

    @Test
    void countByFilterChecksOnlyTopLevelNames() {
        PackedSet set = new PackedSet("gift", pack, pieces("egg"));

        Batch batch = new Batch("b", weighted("flour"), pieces("flax"), set);
        assertEquals(2, service.countByFilter(batch, new BeginStringFilter("fl")));
        assertEquals(1, service.countByFilter(batch, new EndStringFilter("ift")));
        assertEquals(0, service.countByFilter(batch, new BeginStringFilter("egg")));
        assertEquals(3, service.countByFilter(batch, new LengthFilter(0)));
        assertEquals(0, service.countByFilter(new Batch("empty"), new LengthFilter(0)));
    }

    @Test
    void countByFilterDeepFindsNestedItems() {
        PackedSet level3 = new PackedSet("deep", pack, pieces("egg"));
        PackedSet level2 = new PackedSet("mid", pack, level3);
        PackedSet level1 = new PackedSet("top", pack, level2, weighted("flour"));
        Batch batch = new Batch("b", level1, weighted("rice"));

        assertEquals(1, service.countByFilterDeep(batch, new BeginStringFilter("egg")));
        assertEquals(1, service.countByFilterDeep(batch, new BeginStringFilter("flo")));
        assertEquals(1, service.countByFilterDeep(batch, new BeginStringFilter("top")));
        assertEquals(1, service.countByFilterDeep(batch, new BeginStringFilter("ric")));
        assertEquals(0, service.countByFilterDeep(batch, new BeginStringFilter("zzz")));
        assertEquals(2, service.countByFilterDeep(batch, new LengthFilter(0)));
    }

    @Test
    void countByFilterDeepCountsSetOnceEvenIfSeveralMatches() {
        PackedSet set = new PackedSet("fl-set", pack, weighted("flour"), weighted("flax"));
        assertEquals(1, service.countByFilterDeep(new Batch("b", set), new BeginStringFilter("fl")));
    }

    @Test
    void checkAllWeighted() {
        assertTrue(service.checkAllWeighted(new Batch("empty")));
        assertTrue(service.checkAllWeighted(new Batch("b", weighted("a"), weighted("b"))));
        assertFalse(service.checkAllWeighted(new Batch("b", weighted("a"), pieces("b"))));
        assertFalse(service.checkAllWeighted(new Batch("b", new PackedSet("s", pack, weighted("a")))));
    }

    @Test
    void nullArguments() {
        Batch batch = new Batch("b");
        Filter filter = new LengthFilter(0);
        
        assertThrows(NullPointerException.class, () -> service.countByFilter(null, filter));
        assertThrows(NullPointerException.class, () -> service.countByFilter(batch, null));
        assertThrows(NullPointerException.class, () -> service.countByFilterDeep(null, filter));
        assertThrows(NullPointerException.class, () -> service.countByFilterDeep(batch, null));
        assertThrows(NullPointerException.class, () -> service.checkAllWeighted(null));
    }
}
