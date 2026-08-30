public class Demo {

    public static void main(String[] args) {
        LRUCache<Integer, Integer> lruCache = new LRUCache<>(3);
        lruCache.put(1,2);
        lruCache.put(3,4);
        lruCache.put(5,6);
        lruCache.get(1);
        lruCache.put(7,8);
        lruCache.get(7);
        lruCache.get(1);
    }
}
