// Problem: Leetcode 904. Fruit Into Baskets (fruit-into-baskets)
// https://leetcode.com/problems/fruit-into-baskets

import java.util.HashSet;

class Solution {
    public int totalFruit(int[] fruits) {
        HashSet<Integer> currentFruits = new HashSet<>();
        int lastFruit = -1;
        int lastFruitInitialPosition = -1;
        int totalFruits = 0;

        int maxFruits = 0;
        for (int i = 0; i < fruits.length; ++i) {
            int fruit = fruits[i];
            if (currentFruits.contains(fruit) || currentFruits.size() <= 1) {
                currentFruits.add(fruit);
                totalFruits++;
                maxFruits = Math.max(maxFruits, totalFruits);
                if (lastFruit != fruit) {
                    lastFruit = fruit;
                    lastFruitInitialPosition = i;
                }
            } else {
                int fruitToRemove = getDifferent(currentFruits, lastFruit);
                currentFruits.remove(fruitToRemove);
                currentFruits.add(fruit);

                totalFruits = i - lastFruitInitialPosition + 1;
                lastFruit = fruit;
                lastFruitInitialPosition = i;
            }
        }
        return maxFruits;
    }

    int getDifferent(HashSet<Integer> currentFruits, int lastFruit) {
        for (int fruit : currentFruits) {
            if (fruit != lastFruit) {
                return fruit;
            }
        }
        return -1;
    }
}