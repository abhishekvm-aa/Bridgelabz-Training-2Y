public class CustomHashMap {
    static class Entry {
        int key;
        int value;
        Entry next;

        Entry(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private Entry[] buckets;
    private int capacity;

    public CustomHashMap(int capacity) {
        this.capacity = capacity;
        buckets = new Entry[capacity];
    }

    private int getBucketIndex(int key) {
        int h = key % capacity;
        return h < 0 ? h + capacity : h;
    }

    public void put(int key, int value) {
        int index = getBucketIndex(key);
        Entry head = buckets[index];

        while (head != null) {
            if (head.key == key) {
                head.value = value;
                return;
            }
            head = head.next;
        }

        Entry newEntry = new Entry(key, value);
        newEntry.next = buckets[index];
        buckets[index] = newEntry;
    }

    public int get(int key) {
        int index = getBucketIndex(key);
        Entry head = buckets[index];

        while (head != null) {
            if (head.key == key) {
                return head.value;
            }
            head = head.next;
        }
        return -1;
    }

    public void remove(int key) {
        int index = getBucketIndex(key);
        Entry head = buckets[index];
        Entry prev = null;

        while (head != null) {
            if (head.key == key) {
                if (prev == null) {
                    buckets[index] = head.next;
                } else {
                    prev.next = head.next;
                }
                return;
            }
            prev = head;
            head = head.next;
        }
    }

    public static void main(String[] args) {
        CustomHashMap map = new CustomHashMap(16);
        map.put(1, 100);
        map.put(2, 200);
        map.put(17, 1700);
        System.out.println("Key 1: " + map.get(1));
        System.out.println("Key 17: " + map.get(17));
        map.remove(1);
        System.out.println("Key 1 after remove: " + map.get(1));
    }
}
