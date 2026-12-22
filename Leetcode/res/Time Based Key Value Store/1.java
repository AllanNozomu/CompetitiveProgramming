// Problem: Leetcode 981. Time Based Key Value Store (time-based-key-value-store)
// https://leetcode.com/problems/time-based-key-value-store

import java.util.HashMap;
import java.util.TreeMap;

class TimeMap {

    HashMap<String, TreeMap<Integer, String>> db;

    public TimeMap() {
        this.db = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!db.containsKey(key)) {
            db.put(key, new TreeMap<>());
        }
        db.get(key).put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        if (!db.containsKey(key)) {
            return "";
        }
        var value = db.get(key).floorEntry(timestamp);
        return value == null ? "" : value.getValue();
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */