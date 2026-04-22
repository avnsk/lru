import com.example.LRUCache;

public class LRUCacheTest {
    public static void main(String[] args) {
        testBasicPutAndGet();
        testLRUEviction();
        testUpdateValue();
        testOrderChangeOnGet();
        System.out.println("All tests passed successfully!");
    }

    private static void testBasicPutAndGet() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        
        assert "A".equals(cache.get(1)) : "Failed: Key 1 should return A";
        assert "B".equals(cache.get(2)) : "Failed: Key 2 should return B";
    }

    private static void testLRUEviction() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C"); // This should evict key 1 (LRU)

        assert cache.get(1) == null : "Failed: Key 1 should have been evicted";
        assert "B".equals(cache.get(2)) : "Failed: Key 2 should still be in cache";
        assert "C".equals(cache.get(3)) : "Failed: Key 3 should be in cache";
    }

    private static void testUpdateValue() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "A");
        cache.put(1, "Updated A");

        assert "Updated A".equals(cache.get(1)) : "Failed: Key 1 value was not updated";
    }

    private static void testOrderChangeOnGet() {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        
        // Accessing 1 makes it the Most Recently Used (MRU)
        cache.get(1);
        
        // Adding 3 should now evict 2, because 1 was recently accessed
        cache.put(3, "C");

        assert cache.get(2) == null : "Failed: Key 2 should have been evicted";
        assert "A".equals(cache.get(1)) : "Failed: Key 1 should still be in cache";
    }
}
