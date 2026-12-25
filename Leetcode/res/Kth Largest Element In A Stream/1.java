// Problem: Leetcode 703. Kth Largest Element In A Stream (kth-largest-element-in-a-stream)
// https://leetcode.com/problems/kth-largest-element-in-a-stream

import java.util.PriorityQueue;

class KthLargest {
    PriorityQueue<Integer> largests;
    int capacity;

    public KthLargest(int k, int[] nums) {
        largests = new PriorityQueue<>();
        capacity = k;

        for (int num : nums) {
            add(num);
        }
    }
    
    public int add(int val) {
        if (capacity == largests.size()) {
            if (largests.peek() < val) {
                largests.poll();
                largests.add(val);
            }
        } else {
            largests.add(val);
        }
        return largests.peek();
    }
}
/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */