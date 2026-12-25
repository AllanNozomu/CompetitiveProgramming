// Problem: GeeksForGeeks: Top K Frequent in Array (top-k-frequent-elements-in-array)
// https://www.geeksforgeeks.org/problems/top-k-frequent-elements-in-array/1
import java.util.*;

record FrequencyCounter(int number, int frequency) implements Comparable<FrequencyCounter> {

    @Override
    public int compareTo(FrequencyCounter frequencyCounter) {
        int frequencyCompare = frequencyCounter.frequency - frequency;
        if (frequencyCompare != 0) return frequencyCompare;
        
        return frequencyCounter.number - number;
    }

}

class Solution {
    public ArrayList<Integer> topKFreq(int[] arr, int k) {
        HashMap<Integer, Integer> counter = new HashMap<>();

        for (int num : arr) {
            int frequency = counter.getOrDefault(num, 0);
            counter.put(num, frequency + 1);
        }
        
        PriorityQueue<FrequencyCounter> topFrequencies = new PriorityQueue<>();
        for(var numberCounter : counter.entrySet()) {
            topFrequencies.add(new FrequencyCounter(numberCounter.getKey(), numberCounter.getValue()));
        }

        ArrayList<Integer> topNumbers = new ArrayList<>();
        for (int i = 0 ; i < k; ++i) {
            topNumbers.add(topFrequencies.poll().number());
        }
        return topNumbers;
    }
}
