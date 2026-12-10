class Solution {
public:
    int singleNumber(vector<int>& nums) {
        unordered_map<int, int> counter;
        
        for (int num : nums) {
            counter[num]++;
        }
        for (pair<int, int> freqNumber : counter) {
            if (freqNumber.second == 1) return freqNumber.first;
        }
        return 0;
    }
};