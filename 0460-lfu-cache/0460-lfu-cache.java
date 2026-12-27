
import java.util.*;

class LFUCache {

    class Node {
        int key;
        int value;
        int freq;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    int capacity;
    int minFreq;

    HashMap<Integer, Node> keyMap;
    HashMap<Integer, LinkedHashSet<Integer>> freqMap;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;

        keyMap = new HashMap<>();
        freqMap = new HashMap<>();
    }

    public int get(int key) {

        if (!keyMap.containsKey(key)) {
            return -1;
        }

        Node node = keyMap.get(key);

        updateFrequency(node);

        return node.value;
    }

    public void put(int key, int value) {

        if (capacity == 0) {
            return;
        }
        if (keyMap.containsKey(key)) {

            Node node = keyMap.get(key);
            node.value = value;

            updateFrequency(node);
            return;
        }
        if (keyMap.size() == capacity) {

            LinkedHashSet<Integer> set =
                freqMap.get(minFreq);

            int removeKey = set.iterator().next();

            set.remove(removeKey);
            keyMap.remove(removeKey);

            if (set.isEmpty()) {
                freqMap.remove(minFreq);
            }
        }
        Node newNode = new Node(key, value);

        keyMap.put(key, newNode);

        freqMap.putIfAbsent(1, new LinkedHashSet<>());

        freqMap.get(1).add(key);

        minFreq = 1;
    }

    private void updateFrequency(Node node) {

        int oldFreq = node.freq;

        LinkedHashSet<Integer> oldSet =
            freqMap.get(oldFreq);

        oldSet.remove(node.key);

        if (oldSet.isEmpty()) {

            freqMap.remove(oldFreq);

            if (minFreq == oldFreq) {
                minFreq++;
            }
        }

        node.freq++;

        freqMap.putIfAbsent(
            node.freq, new LinkedHashSet<>()
        );

        freqMap.get(node.freq).add(node.key);
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */