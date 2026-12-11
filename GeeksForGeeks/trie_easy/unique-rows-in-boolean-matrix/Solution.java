// Problem: GeeksForGeeks: Unique Rows In Boolean Matrix (unique-rows-in-boolean-matrix)
// https://www.geeksforgeeks.org/problems/unique-rows-in-boolean-matrix/1
import java.util.ArrayList;

class Solution {
    public class Node {
        Node one;
        Node zero;
    }

    public ArrayList<ArrayList<Integer>> uniqueRow(int[][] mat) {
        Node root = new Node();
        var result = new ArrayList<ArrayList<Integer>>();

        for (var row : mat) {
            if (!nodeExists(root, row, 0)) {
                insertNode(root, row, 0);
                var rowList = new ArrayList<Integer>();
                for (int i = 0 ; i < row.length; ++i) {
                    rowList.add(row[i]);
                }
                result.add(rowList);
            }
        }
        return result;
    }

    public boolean nodeExists(Node node, int[] row, int index) {
        if (node == null) {
            return false;
        }
        if (index == row.length) {
            return true;
        }
        if (row[index] == 0){
            return nodeExists(node.zero, row, index + 1);
        }
        return nodeExists(node.one, row, index + 1);
    }

    public void insertNode(Node node, int[] row, int index) {
        if (index == row.length) return;
        if (row[index] == 0) {
            if (node.zero == null) {
                node.zero = new Node();
            }
            insertNode(node.zero, row, index + 1);
        } else {
            if (node.one == null) {
                node.one = new Node();
            }
            insertNode(node.one, row, index + 1);
        }
    }
}