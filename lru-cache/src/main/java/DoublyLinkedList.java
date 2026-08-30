public class DoublyLinkedList<K, V> {

    private final Node<K,V> lruNode = new Node<>();
    private final Node<K,V> mruNode = new Node<>();

    public DoublyLinkedList() {
        lruNode.next = mruNode;
        lruNode.prev = null;
        mruNode.prev = lruNode;
        mruNode.next = null;
    }

    public void insertNode(Node<K,V> node) {
        node.next = mruNode;
        node.prev = mruNode.prev;
        mruNode.prev.next = node;
        mruNode.prev = node;
    }

    public void removeNode(Node<K,V> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public Node<K,V> evict() {
        Node<K,V> evictedNode = lruNode.next;
        lruNode.next = evictedNode.next;
        evictedNode.prev = lruNode;
        return evictedNode;
    }

    public Node<K, V> getLruNode() {
        return lruNode;
    }

    public Node<K, V> getMruNode() {
        return mruNode;
    }
}
