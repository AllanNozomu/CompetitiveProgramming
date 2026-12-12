// Problem: Leetcode 135. Candy (candy)
// https://leetcode.com/problems/candy
/*

[1,3,2,2,1]
[1,2,1,2,1]

*/

import java.util.ArrayList;
import java.util.Collections;

class Solution {
    record Child(int position, int rating) implements Comparable<Child> {

        @Override
        public int compareTo(Solution.Child child) {
            int comparison = Integer.compare(rating, child.rating);
            if (comparison != 0) {
                return comparison;
            }
            return Integer.compare(position, child.position);
        }
        
    }

    public int candy(int[] ratings) {
        if (ratings.length == 1) {
            return 1;
        }

        int candyCounter = 0;
        ArrayList<Child> children = new ArrayList<Child>();
        int[] candies = new int[ratings.length];

        for (int i = 0 ; i < ratings.length; ++i) {
            children.add(new Child(i, ratings[i]));
        }
        Collections.sort(children);
        for (var child : children) {
            candyCounter += distributeCandy(child, candies, ratings);
        }
        return candyCounter;
    }

    public int distributeCandy( Child child, int[] candies, int[] ratings) {
        if (child.position == 0 && candies.length > 1) {
            candies[child.position] = candies[1] + 1;
        } else {
            if (child.rating > ratings[child.position - 1]) {
                candies[child.position] = candies[child.position - 1] + 1;
            } else {
                candies[child.position] = 1;
            }
            if (child.position < candies.length - 1) {
                candies[child.position] = Math.max(candies[child.position], candies[child.position + 1] + 1);
            }
        }
        return candies[child.position];
    }
}