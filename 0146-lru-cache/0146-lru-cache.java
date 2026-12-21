class ll{
    int key;
    int value;
    ll next;
    ll prev;
    ll(int key,int value){
        this.key=key;
        this.value=value;
        this.next=null;
        this.prev=null;
    }
}
class LRUCache {
    HashMap<Integer,ll> mp=new HashMap<>();
    int capacity;
    ll head;
    ll tail;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        head=new ll(-1, -1);
        tail=new ll(-1,-1);
        head.next=tail;
        tail.prev=head;
    }
    public void insertnode(ll node){
        ll nextnode=head.next;
        head.next=node;
        node.prev=head;
        node.next=nextnode;
        nextnode.prev=node;
    }
    public void deletenode(ll node){
        node.prev.next = node.next;
        node.next.prev = node.prev;

        node.next = null;
        node.prev = null;
    }
    public int get(int key) {
        if (mp.containsKey(key)){
            ll get=mp.get(key);
            deletenode(get);
            insertnode(get);
            return get.value;
        }
        else{
            return -1;
        }
    }
    public int deletelast(){
        ll node=tail.prev;
        ll prevnode=tail.prev.prev;
        prevnode.next=tail;
        tail.prev=prevnode;
        int val=node.key;
        node.next=null;
        node.prev=null;
        return val;
    }
    public void put(int key, int value) {
        if (mp.containsKey(key)){
            ll get=mp.get(key);
            get.value=value;
            deletenode(get);
            insertnode(get);
        }
        else if(capacity>0 && !mp.containsKey(key)){
            ll newnode=new ll(key, value);
            insertnode(newnode);
            mp.put(key, newnode);
            capacity--;
        }
        else if(capacity==0 && !mp.containsKey(key)){
            ll newnode=new ll(key, value);
            int val=deletelast();
            mp.remove(val);
            insertnode(newnode);
            mp.put(key, newnode);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */