class HashMap {
    private class Entry {
        String key;
        Integer value;
        Entry next;

        Entry(String key, Integer value) {
            this.key = key;
            this.value = value;
        }
    }

    private Entry[] buckets;
    private int size = 16;

    public HashMap() {
        buckets = new Entry[size];
    }

    private int hash(String key) {
        return key.hashCode() % size;
    }

    public void put(String key, Integer value) {
        int index = hash(key);
        Entry entry = buckets[index];
        while (entry != null) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
            entry = entry.next;
        }
        Entry newEntry = new Entry(key, value);
        newEntry.next = buckets[index];
        buckets[index] = newEntry;
    }

    public Integer get(String key) {
        int index = hash(key);
        Entry entry = buckets[index];
        while (entry != null) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
            entry = entry.next;
        }
        return null;
    }
}

public class CustomHashMapTest {
    public static void main(String[] args) {
        HashMap map = new HashMap();
        map.put("Ashok", 100);
        map.put("John", 90);
        System.out.println(map.get("Ashok"));
    }
}