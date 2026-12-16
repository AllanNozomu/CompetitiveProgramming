// Problem: Leetcode 380. Insert Delete GetRandom O(1) (insert-delete-getrandom-o1)
// https://leetcode.com/problems/insert-delete-getrandom-o1

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

class RandomizedSet {

    ArrayList<Integer> numbersForRandom;
    HashMap<Integer, Integer> numbersPositions;
    Random random;

    public RandomizedSet() {
        numbersForRandom = new ArrayList<>();
        numbersPositions = new HashMap<>();
        random = new Random();
    }
    
    public boolean insert(int val) {
        var contains = numbersPositions.containsKey(val);
        if (!contains) {
            numbersPositions.put(val, numbersForRandom.size());
            numbersForRandom.add(val);
        }
        return !contains;
    }
    
    public boolean remove(int val) {
        var contains = numbersPositions.containsKey(val);
        if (contains) {
            int position = numbersPositions.get(val);
            numbersPositions.remove(val);
            if (position != numbersForRandom.size() - 1) {
                int lastNumber = numbersForRandom.get(numbersForRandom.size() - 1);
                numbersPositions.put(lastNumber, position);
                numbersForRandom.set(position, lastNumber);
            }
            numbersForRandom.remove(numbersForRandom.size() - 1);
        }
        return contains;
    }
    
    public int getRandom() {
        int randomIndex =  random.nextInt(numbersForRandom.size());
        return numbersForRandom.get(randomIndex);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */