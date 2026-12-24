// Problem: GeeksForGeeks: K-th of Two Sorted Arrays (k-th-element-of-two-sorted-array1317)
// https://www.geeksforgeeks.org/problems/k-th-element-of-two-sorted-array1317/1
import java.util.*;

class Solution {
    public int kthElement(int a[], int b[], int k) {
        int indexA = 0;
        int indexB = 0;
        int answer = 0;
        for (int i = 0 ; i < k; ++i) {
            if (indexA >= a.length) {
                answer = b[indexB];
                indexB++;
            } else if (indexB >= b.length) {
                answer = a[indexA];
                indexA++;
            } else if (a[indexA] < b[indexB]) {
                answer = a[indexA];
                indexA++;
            } else {
                answer = b[indexB];
                indexB++;
            }
        }
        return answer;
    }
}