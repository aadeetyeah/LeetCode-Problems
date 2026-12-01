class LRUCache {
    private int capacity;

    Map<Integer,Integer> cache;
    Queue<Integer> queue;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();
        queue = new LinkedList<>();
    }
    
    public int get(int key) {
        if(!cache.containsKey(key)){
            return -1;
        }
        queue.remove(key);
        queue.add(key);
        return cache.get(key);
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            queue.remove(key);
            queue.add(key);
            cache.put(key,value);
            return;
        }
        if(cache.size() == capacity){
            int removalKey = queue.poll();
            cache.remove(removalKey);
        }
        cache.put(key,value);
        queue.add(key);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */