// Problem: Leetcode 68. Text Justification (text-justification)
// https://leetcode.com/problems/text-justification

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        ArrayList<String> justified = new ArrayList<>();
        
        int currentCharCount = 0;
        ArrayList<String> currentLine = new ArrayList<>();
        for (String word : words) {
            if (canInsertWord(word, currentLine.size(), currentCharCount, maxWidth)) {
                currentCharCount += word.length();
                currentLine.add(word);
            } else {
                justified.add(justify(currentLine, maxWidth, false));

                currentLine = new ArrayList<>();
                currentCharCount = word.length();
                currentLine.add(word);
            }
        }
        if (currentLine.size() > 0) {
            justified.add(justify(currentLine, maxWidth, true));
        }
        return justified;
    }

    public boolean canInsertWord(String word, int nWords, int nCharacters, int maxWidth) {
        if (word.length() + nWords + nCharacters <= maxWidth) {
            return true;
        }
        return false;
    }

    public String justify(List<String> words, int maxWidth, boolean lastLine) {
        StringBuilder sb = new StringBuilder();
        if (words.size() == 1) {
            String word = words.get(0);
            sb.append(word).append(emptySpaces(maxWidth - word.length()));
        } else if (lastLine) {
            String joinnedWords = String.join(" ", words);
            sb.append(joinnedWords).append(emptySpaces(maxWidth - joinnedWords.length()));
        } else {
            int characters = words.stream().map(String::length).reduce(0, (acc, x) -> x + acc);
            int emptySpaces = maxWidth - characters;
            int numberOfSpaces = words.size() - 1;
            int spaceWidth = emptySpaces / numberOfSpaces;
            int leadingSpace = emptySpaces % numberOfSpaces;

            sb.append(words.get(0));
            for (int i = 1;  i < words.size(); ++i) {
                if (i <= leadingSpace) {
                    sb.append(emptySpaces(spaceWidth + 1));
                } else {
                    sb.append(emptySpaces(spaceWidth));
                }
                sb.append(words.get(i));
            }
        }
        return sb.toString();
    }

    public String emptySpaces(int qty) {
        StringBuilder sb = new StringBuilder();
        while(qty-- > 0) {
            sb.append(" ");
        }
        return sb.toString();
    }
}