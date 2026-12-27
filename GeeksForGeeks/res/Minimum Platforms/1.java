// Problem: GeeksForGeeks: Minimum Platforms (minimum-platforms-1587115620)
// https://www.geeksforgeeks.org/problems/minimum-platforms-1587115620/1
import java.util.*;

class Solution {

    enum ActionType {
        ARR,
        DEP
    }

    record Action(int time, ActionType type) implements Comparable<Action> {
        public int compareTo(Action action) {
            if (time == action.time) {
                if (type == action.type) return 0;
                if (type == ActionType.ARR) return -1;
                return 1;
            }
            return time - action.time;
        }
    }

    public int minPlatform(int arr[], int dep[]) {
        Action[] actions = new Action[arr.length * 2];
        for (int i = 0; i < arr.length; ++i) {
            actions[2 * i] = new Action(arr[i], ActionType.ARR);
            actions[2 * i + 1] = new Action(dep[i], ActionType.DEP);
        }
        Arrays.sort(actions);

        int currenTrains = 0;
        int maxPlatforms = 0;
        for (var action : actions) {
            switch (action.type) {
                case ActionType.ARR:
                    currenTrains++;
                    maxPlatforms = Math.max(currenTrains, maxPlatforms);
                    break;
                case ActionType.DEP:
                    currenTrains--;
                    break;
            }
        }

        return maxPlatforms;
    }
}
