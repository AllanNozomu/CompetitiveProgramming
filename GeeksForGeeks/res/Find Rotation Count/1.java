// Problem: GeeksForGeeks: Find Rotation Count (rotation4723)
// https://www.geeksforgeeks.org/problems/rotation4723/1
import java.util.*;

class Solution {
    public int findKRotation(int arr[]) {
        for (int i = 1; i < arr.length; ++i) {
            if (arr[i - 1] > arr[i]) {
                return i;
            }
        }

        return 0;
    }
}