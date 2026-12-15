// Problem: Leetcode 2024. Maximize The Confusion Of An Exam (maximize-the-confusion-of-an-exam)
// https://leetcode.com/problems/maximize-the-confusion-of-an-exam
class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int trueAnswers = maxConsecutiveAnswers(answerKey, k, 'T');
        int falseAnswers = maxConsecutiveAnswers(answerKey, k, 'F');

        return Math.max(trueAnswers, falseAnswers);
    }

    public int maxConsecutiveAnswers(String answerKey, int k, char desiredChar) {
        int left = 0;
        int right = 0;
        int changesRemaining = k;
        int best = 0;
        int currentCount = 0;

        for (; right < answerKey.length(); ++right) {
            if (answerKey.charAt(right) == desiredChar) {
                currentCount++;
                best = Math.max(currentCount, best);
            } else {
                if (changesRemaining > 0) {
                    changesRemaining--;
                    currentCount++;
                    best = Math.max(currentCount, best);
                } else {
                    while(changesRemaining == 0) {
                        if (answerKey.charAt(left) != desiredChar) {
                            changesRemaining++;
                        }
                        left++;
                        currentCount--;
                    }
                    changesRemaining--;
                    currentCount++;
                }
            }
        }
        return best;
    }
}