// Problem: Leetcode 227. Basic Calculator II (basic-calculator-ii)
// https://leetcode.com/problems/basic-calculator-ii
class Solution {
public:
    int calculate(string s) {
        vector<int> numbers;
        vector<int> operations;
        
        int currentNumber = 0;
        for (char c : s) {
            if (c == ' ') continue;
            
            if (c >= '0' && c <= '9') {
                currentNumber *= 10;
                currentNumber += c - '0';
            } else {
                numbers.push_back(currentNumber);
                currentNumber = 0;
                
                if (operations.size()){
                    switch(operations[operations.size() - 1]) {
                        case '*':
                        case '/': {
                            int right = numbers[numbers.size() - 1];
                            int left = numbers[numbers.size() - 2];
                            numbers.pop_back();
                            numbers.pop_back();
                            if (operations[operations.size() - 1] == '*')
                                numbers.push_back(right * left);
                            else
                                numbers.push_back(left / right);
                            operations.pop_back();
                            break;
                        }
                        default:
                            break;
                    }
                }
                operations.push_back(c);
            }
        }
        numbers.push_back(currentNumber);
        if (operations.size()){
            switch(operations[operations.size() - 1]) {
                case '*':
                case '/':
                {
                    int right = numbers[numbers.size() - 1];
                    int left = numbers[numbers.size() - 2];
                    numbers.pop_back();
                    numbers.pop_back();
                    if (operations[operations.size() - 1] == '*')
                        numbers.push_back(right * left);
                    else
                        numbers.push_back(left / right);
                    operations.pop_back();
                    break;
                }
                default:
                    break;
            }
        }
        int res = numbers[0];
        int counter = 0;
        for (char operation : operations){
            if (operation == '-'){
                res -= numbers[++counter];
            } else {
                res += numbers[++counter];
            }
        }
        return res;
    }
};