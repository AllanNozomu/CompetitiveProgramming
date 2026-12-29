// Problem: Leetcode 295. Find Median From Data Stream (find-median-from-data-stream)
// https://leetcode.com/problems/find-median-from-data-stream

import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;

class MedianFinder {
    int qty;
    ArrayList<Integer> median;
    PriorityQueue<Integer> lowerHalf;
    PriorityQueue<Integer> greaterHalf;

    public MedianFinder() {
        qty = 0;
        median = new ArrayList<>();
        lowerHalf = new PriorityQueue<>(Comparator.reverseOrder());
        greaterHalf = new PriorityQueue<>(Comparator.naturalOrder());
    }
    
    public void addNum(int num) {
        qty++;
        if (qty == 1) {
            median.add(num);
            return;
        }

        lowerHalf.add(num);
        for (int medianNum : median) {
            lowerHalf.add(medianNum);
        }
        greaterHalf.add(lowerHalf.poll());
        for (int i = 0 ; i < median.size(); ++i) {
            greaterHalf.add(lowerHalf.poll());
        }
        lowerHalf.add(greaterHalf.poll());
        median.add(greaterHalf.poll());
        if (qty % 2 == 0) {
            median.add(lowerHalf.poll());
        }
    }
    
    public double findMedian() {
        if (median.size() == 1) {
            return median.get(0);
        } else {
            return ((double)median.get(0) + (double)median.get(1)) / 2;
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */