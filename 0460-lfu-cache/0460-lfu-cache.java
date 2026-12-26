class Node {
    int key;
    int value;
    Node next;
    int freq = 1;
    Node prev;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class DoublyList {
    Node head;
    Node tail;

    DoublyList() {
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    public void insertnode(Node node) {
        Node nextnode = head.next;
        head.next = node;
        node.prev = head;
        node.next = nextnode;
        nextnode.prev = node;
    }

    public void deletenode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;

        node.next = null;
        node.prev = null;
    }

    public int deletelast() {
        Node node = tail.prev;
        Node prevnode = tail.prev.prev;
        prevnode.next = tail;
        tail.prev = prevnode;
        int val = node.key;
        node.next = null;
        node.prev = null;
        return val;
    }
}

class LFUCache {
    HashMap<Integer, Node> mp;
    TreeMap<Integer, DoublyList> np;
    int capacity;

    public LFUCache(int capacity) {
        mp = new HashMap<>();
        np = new TreeMap<>();
        this.capacity = capacity;
    }

    public int get(int key) {
        if (mp.containsKey(key)) {
            Node get = mp.get(key);
            DoublyList list = np.get(get.freq);
            list.deletenode(get);
            if (np.get(get.freq).head.next == np.get(get.freq).tail) {
                np.remove(get.freq);
            }
            get.freq++;
            if (np.get(get.freq) == null) {
                DoublyList newlist = new DoublyList();
                newlist.insertnode(get);
                np.put(get.freq, newlist);
            } else {
                DoublyList newlist = np.get(get.freq);
                newlist.insertnode(get);
            }
            return get.value;
        }
        return -1;
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }
        if (mp.containsKey(key)) {
            Node get = mp.get(key);
            get.value = value;
            int oldfreq = get.freq;
            DoublyList oldlist = np.get(oldfreq);

            oldlist.deletenode(get);
            if (oldlist.head.next == oldlist.tail) {
                np.remove(oldfreq);
            }
            get.freq++;
            if (np.get(get.freq) == null) {
                DoublyList newlist = new DoublyList();
                newlist.insertnode(get);
                np.put(get.freq, newlist);
            } else {
                np.get(get.freq).insertnode(get);
            }
        } else if (mp.size() < capacity) {
            Node newnode = new Node(key, value);
            if (np.get(newnode.freq) == null) {
                DoublyList list = new DoublyList();
                list.insertnode(newnode);
                np.put(newnode.freq, list);
                mp.put(key, newnode);
            } else {
                DoublyList list = np.get(newnode.freq);
                list.insertnode(newnode);
                np.put(newnode.freq, list);
                mp.put(key, newnode);
            }
        } else {
            Node newnode = new Node(key, value);
            DoublyList list = np.get(np.firstKey());
            int val = list.deletelast();
            mp.remove(val);
            if (list.head.next == list.tail) {
                np.remove(np.firstKey());
            }
            if (np.get(1) == null) {
                DoublyList newlist = new DoublyList();
                newlist.insertnode(newnode);
                np.put(1, newlist);
            } else {
                np.get(1).insertnode(newnode);
            }
            mp.put(key, newnode);
        }
    }
}