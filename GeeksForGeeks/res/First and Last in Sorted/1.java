// Problem: GeeksForGeeks: First and Last in Sorted (first-and-last-occurrences-of-x3116)
// https://www.geeksforgeeks.org/problems/first-and-last-occurrences-of-x3116/1
import java.util.*;

class Solution {
    ArrayList<Integer> find(int arr[], int x) {
        var res = new ArrayList<Integer>();
        res.add(firstOccurence(arr, x));
        res.add(lastOccurence(arr, x));

        return res;
    }

    int firstOccurence(int arr[], int x) {
        int left = 0;
        int right = arr.length - 1;

        while(left < right) {
            int mid = (left + right) / 2;

            if (x <= arr[mid]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        if (arr[left] == x) return left;
        return -1;
    }

    int lastOccurence(int arr[], int x) {
        int left = 0;
        int right = arr.length - 1;

        while(left < right) {
            int mid = (left + right + 1) / 2;

            if (x >= arr[mid]) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        if (arr[left] == x) return left;
        return -1;
    }
}