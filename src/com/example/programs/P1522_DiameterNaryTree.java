package com.example.programs;
/*
Given a root of an N-ary tree, you need to compute the length of the diameter of the tree.
The diameter of an N-ary tree is the length of the longest path between any two nodes in the tree.
This path may or may not pass through the root.
N-ary-Tree input serialization is represented in their level order traversal, each group of children
 is separated by the null value.


Sample Cases

• Example 1. Input root = [1, null, 3, 2, 4, null, 5, 6] returns 3 (the longest path is [5, 3, 1, 2] or [5, 3, 1, 4], which has 3 edges).
• Example 2. Input root = [1, null, 2, null, 3, 4, null, 5, null, 6] returns 4 (the longest path is [5, 3, 2, 4, 6], which stays inside node 2's subtree and has 4 edges).
• Example 3. Input root = [1, null, 2, 3, 4, 5, null, null, 6, 7, null, 8, null, 9, 10, null, null, 11, null, 12, null, 13, null, null, 14] returns 7.

Constraints

• Height. The depth of the N-ary tree is less than or equal to 1000.
• Node count. The total number of nodes is between [1, 10^4].

 */
public class P1522_DiameterNaryTree {
    public int diameter(Node root) {
        int[] a = dfs(root);
        return a[1];
    }

    private int[] dfs(Node root) {
        if (root == null)
            return new int[]{0, 0};
        int max1 = 0;
        int max2 = 0;
        int max_diam = 0;
        for (Node child : root.children) {
            int[] ans = dfs(child);
            max_diam = Math.max(max_diam, ans[1]);
            if (ans[0] > max1) {
                max2 = max1;
                max1 = ans[0];
            } else if (ans[0] > max2) {
                max2 = ans[0];
            }
        }
        int max = Math.max(max1, max2);//full
        return new int[]{max + 1, Math.max(max_diam, max1 + max2)};
    }

    public static void main(String[] args) throws Exception {
        TestRunner.run(P1522_DiameterNaryTree.class, "tests/trees/DiameterOfNAryTree.txt");
    }
}
