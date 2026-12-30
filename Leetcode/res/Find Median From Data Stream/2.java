// Problem: Leetcode 295. Find Median From Data Stream (find-median-from-data-stream)
// https://leetcode.com/problems/find-median-from-data-stream

import java.util.Comparator;
import java.util.PriorityQueue;

class MedianFinder {
    PriorityQueue<Integer> lowerHalf;
    PriorityQueue<Integer> greaterHalf;

    public MedianFinder() {
        lowerHalf = new PriorityQueue<>(Comparator.reverseOrder());
        greaterHalf = new PriorityQueue<>(Comparator.naturalOrder());
    }
    
    public void addNum(int num) {
        lowerHalf.add(num);
        greaterHalf.add(lowerHalf.poll());
        if (greaterHalf.size() > lowerHalf.size()) {
            lowerHalf.add(greaterHalf.poll());
        }
    }
    
    public double findMedian() {
        if (lowerHalf.size() > greaterHalf.size()) {
            return lowerHalf.peek();
        }
        return ((double) lowerHalf.peek() + (double)greaterHalf.peek()) / 2;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */