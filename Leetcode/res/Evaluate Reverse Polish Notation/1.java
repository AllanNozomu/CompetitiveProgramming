// Problem: Leetcode 150. Evaluate Reverse Polish Notation (evaluate-reverse-polish-notation)
// https://leetcode.com/problems/evaluate-reverse-polish-notation

import java.util.ArrayDeque;

class Solution {
    public int evalRPN(String[] tokens) {
        
        ArrayDeque<Integer> numbers = new ArrayDeque<>();

        for (String token : tokens) {
            if (isNumber(token)) {
                var number = Integer.parseInt(token);
                numbers.push(number);
            } else {
                int right = numbers.pop();
                int left = numbers.pop();
                int res;
                switch (token) {
                case "+": res = left + right; break;
                case "-": res = left - right; break;
                case "*": res = left * right; break;
                default:  res = left / right; break;
                }
                numbers.push(res);
            }
        }
        return numbers.pop();
    }

    boolean isNumber(String token) {
        switch (token) {
            case "+":
            case "-":
            case "*":
            case "/":
                return false;
        }
        return true;
    }
}