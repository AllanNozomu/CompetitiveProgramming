// Problem: GeeksForGeeks: Overlapping Intervals  (overlapping-intervals--170633)
// https://www.geeksforgeeks.org/problems/overlapping-intervals--170633/1
import java.util.*;

class Solution {
    record Interval(int start, int end) implements Comparable<Interval> {

        public int compareTo(Interval interval) {
            if (start == interval.start) {
                return end - interval.end;
            }
            return start - interval.start;
        }
    }

    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {
        PriorityQueue<Interval> intervals = new PriorityQueue<>();
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        if (arr.length == 0) {
            return result;
        }

        for (var arrInterval : arr) {
            intervals.add(new Interval(arrInterval[0], arrInterval[1]));
        }

        var currentInterval = intervals.poll();
        int currStart = currentInterval.start;
        int currEnd = currentInterval.end;
        while(!intervals.isEmpty()) {
            currentInterval = intervals.poll();

            if (currentInterval.start <= currEnd) {
                currEnd = Math.max(currentInterval.end, currEnd);
            } else {
ArrayList<Integer> interval = new ArrayList<>();
                interval.add(currStart);
                interval.add(currEnd);
                result.add(interval);

                currStart = currentInterval.start;
                currEnd = currentInterval.end;

                
            }
        }
        ArrayList<Integer> interval = new ArrayList<>();
        interval.add(currStart);
        interval.add(currEnd);
        result.add(interval);

        return result;
    }
}