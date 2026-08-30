import java.util.HashMap;

public class LRUCache<K,V> {

    private int capacity;
    private final HashMap<K, Node<K,V>> map;
    private final DoublyLinkedList<K,V> dll;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>(capacity);
        this.dll = new DoublyLinkedList<>();
    }

    public synchronized void put(K key, V value) {
        if (map.containsKey(key)) {
            Node<K, V> node = map.get(key);
            node.setValue(value);
            this.dll.removeNode(node);
            this.dll.insertNode(node);
        } else {
            Node<K, V> newNode = new Node<>(key, value);
            if(map.size() == capacity) {
                dll.evict();
                dll.insertNode(newNode);
            } else {
                dll.insertNode(newNode);
            }
            map.put(key, newNode);
        }
        this.print();
    }

    public synchronized V get(K key) {
        Node<K,V> node = map.get(key);
        this.dll.removeNode(node);
        this.dll.insertNode(node);
        this.print();
        return node.getValue();
    }

    public void print() {
        Node<K,V> ptr = dll.getLruNode().next;
        while(ptr != dll.getMruNode()) {
            System.out.print(ptr.getKey() + "," + ptr.getValue() + "  ");
            ptr = ptr.next;
        }
        System.out.println();
    }
}
