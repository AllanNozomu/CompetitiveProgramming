// Problem: GeeksForGeeks: Search In A Rotated Array (search-in-a-rotated-array4618)
// https://www.geeksforgeeks.org/problems/search-in-a-rotated-array4618/1
import java.util.*;

class Solution {
    int search(int[] arr, int key) {
        
        int changePoint = 0;
        for (int i = 1; i < arr.length; ++i) {
            if (arr[i - 1] > arr[i]) {
                changePoint = i;
            }
        }
        int leftSearch = binarySearch(0, changePoint - 1, arr, key);
        int rightSearch = binarySearch(changePoint, arr.length - 1, arr, key);
        
        return Math.max(leftSearch, rightSearch);
    }

    int binarySearch(int left, int right, int[] arr, int key) {
        while(left < right) {
            int mid = (left + right) / 2;

            if (arr[mid] == key) return mid;

            if (key > arr[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        if (arr[left] == key) return left;
        return -1;
    }
}