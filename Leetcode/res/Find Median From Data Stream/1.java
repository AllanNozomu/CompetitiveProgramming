// Problem: Leetcode 295. Find Median From Data Stream (find-median-from-data-stream)
// https://leetcode.com/problems/find-median-from-data-stream
class MedianFinder {
    int[] numbers;
    int qty;

    public MedianFinder() {
        numbers = new int[50001];
        qty = 0;
    }
    
    public void addNum(int num) {
        numbers[qty] = num;
        qty++;
    }
    
    public double findMedian() {
        if (qty % 2 == 1) {
            double median = (double)kElement(qty / 2, 0, qty - 1);
            return median;
        }
        double median = ((double)kElement(qty / 2, 0, qty - 1) + (double)kElement(qty / 2 - 1, 0, qty - 1)) / 2;
        return median;
    }

    private int kElement(int k, int left, int right) {
        int smaller = 0;
        int mid = (left + right) / 2;
        swap(right, mid);
        int pivot = numbers[right];

        for (int i = left; i < right; ++i) {
            if (numbers[i] < pivot) {
                swap(i, left + smaller);
                smaller++;
            }
        }
        int pivotPosition = left + smaller;
        swap(pivotPosition, right);
        if (pivotPosition == k) {
            return numbers[k];
        }
        if (pivotPosition < k) {
            return kElement(k, pivotPosition + 1, right);
        }
        return kElement(k, left, pivotPosition - 1);
    }

    private void swap(int x, int y) {
        int temp = numbers[x];
        numbers[x] = numbers[y];
        numbers[y] = temp;
    }

    private void printNumbers() {
        System.out.print("[");
        for (int i = 0; i < qty; ++i) {
            System.out.print(numbers[i] + " ");
        }
        System.out.print("]");
        System.out.println();
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */