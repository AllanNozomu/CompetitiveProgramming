// Problem: GeeksForGeeks: Alien Dictionary (alien-dictionary)
// https://www.geeksforgeeks.org/problems/alien-dictionary/1
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

class Solution {
public String findOrder(String[] words) {
    var graphAfter = new HashMap<Character, HashSet<Character>>();
    var graphBefore = new HashMap<Character, HashSet<Character>>();

    for (String word : words) {
        for (char c : word.toCharArray()) {
            graphAfter.putIfAbsent(c, new HashSet<>());
            graphBefore.putIfAbsent(c, new HashSet<>());
        }
    }

    for (int w = 1; w < words.length; ++w) {
        var before = words[w - 1];
        var current = words[w];

        if (before.startsWith(current) && before.length() > current.length()) {
            return "";
        }

        for (int i = 0; i < before.length() && i < current.length(); ++i) {
            if (before.charAt(i) != current.charAt(i)) {
                graphAfter.get(before.charAt(i)).add(current.charAt(i));
                graphBefore.get(current.charAt(i)).add(before.charAt(i));
                break;
            }
        }
    }

    StringBuilder order = new StringBuilder();
    LinkedList<Character> toRemove = new LinkedList<Character>();
    for (var entry : graphAfter.entrySet()) {
        if (entry.getValue().isEmpty()) {
            toRemove.add(entry.getKey());
        }
    }
    while(!toRemove.isEmpty()) {
        var curr = toRemove.poll();
        order.append(curr);

        for (var before : graphBefore.get(curr)) {
            var afterSet = graphAfter.get(before);
            afterSet.remove(curr);
            if (afterSet.isEmpty()) {
                toRemove.add(before);
            }
        }
    }
    if (order.length() == graphAfter.size()) {
        return order.reverse().toString();
    }
    return "";
}
}