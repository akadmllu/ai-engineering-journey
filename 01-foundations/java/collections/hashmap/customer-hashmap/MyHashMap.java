public class MyHashMap<K, V> {
    int capacity = 16;
    int size;
    float loadFactor = 0.75f;
    int threshold = (int) (capacity * loadFactor);
    Node<K, V>[] table;

    public MyHashMap() {
        this.table = new Node[capacity];
    }

    private int hash(K key) {
        int h;
        return key == null ? 0 : (h = key.hashCode()) ^ (h >>> 16);
    }

    private int getBucketIndex(int hash) {
        return (capacity - 1) & hash;
    }

    public void put(K key, V value) {
        int hash = hash(key);
        int bucketIndex = getBucketIndex(hash);
        if (table[bucketIndex] == null) {
            Node<K, V> newNode = new Node<K, V>(hash, key, value, null);
            table[bucketIndex] = newNode;

            afterInsertion();
            return;
        }

        Node<K, V> node = table[bucketIndex];

        while (node != null) {
            if (node.hash == hash) {
                if (node.key == key || (node.key != null && node.key.equals(key))) {
                    node.value = value;
                    return;
                }

            }
            if (node.next == null) {
                node.next = new Node<K, V>(hash, key, value, null);
                
                afterInsertion();
                return;
            }

            node = node.next;
        }
    }

    private void afterInsertion() {
        this.size++;

        if (this.size > this.threshold) {
            resize();
        }
    }

    public V get(K key) {
        int hash = hash(key);
        int bucketIndex = getBucketIndex(hash);
        if (table[bucketIndex] == null) {
            return null;
        } 
        else {
            Node<K, V> node = table[bucketIndex];
            while (node != null) {
                if (node.hash == hash) {
                    if (node.key == key || (node.key != null && node.key.equals(key))) {
                        return node.value;
                    }
                }
                node = node.next;
            }
            return null;
        }
    }

    private void resize() {
        Node<K, V>[] oldTable = this.table;
        int oldCapacity = this.capacity;

        this.capacity = oldCapacity * 2;
        this.table = new Node[capacity];

        for (int i = 0; i < oldTable.length; i++) {
            Node<K, V> node = oldTable[i];

            if (node == null) {
                continue;
            }

            Node<K, V> lowHead = null;
            Node<K, V> lowTail = null;

            Node<K, V> highHead = null;
            Node<K, V> highTail = null;

            while (node != null) {
                Node<K, V> nextNode = node.next;
                node.next = null;

                if ((node.hash & oldCapacity) == 0) {
                    if (lowHead == null)
                        lowHead = node;
                    else
                        lowTail.next = node;

                    lowTail = node;
                } else {
                    if (highHead == null)
                        highHead = node;
                    else
                        highTail.next = node;

                    highTail = node;
                }

                node = nextNode;
            }

            table[i] = lowHead;
            table[i + oldCapacity] = highHead;
        }

        this.threshold = (int) (capacity * loadFactor);
    }

    public void testHash(K key) {
        int spreadHash = hash(key);
        int index = getBucketIndex(spreadHash);

        System.out.println("\nKey : " + key);
        System.out.println("Spread Hash : " + spreadHash);
        System.out.println("Bucket Index : " + index);
    }
}