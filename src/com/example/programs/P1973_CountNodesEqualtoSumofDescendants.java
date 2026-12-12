package com.example.programs;

/*
Given the root of a binary tree, return the number of nodes where the value of the node is
equal to the sum of the values of its descendants.
• A descendant of a node x is any node that lies on a path going downward from x to
some leaf node (children, grandchildren, etc.—excluding x itself).
• If a node has no descendants (a leaf node), the sum of its descendants is considered to be 0
 */
public class P1973_CountNodesEqualtoSumofDescendants {
    public int equalToDescendants(TreeNode root) {
        int[] res = dfs(root);
        return res[1];
    }

    private int[] dfs(TreeNode root) {
        if (root == null)
            return new int[]{0, 0};
        int[] left = dfs(root.left);
        int[] right = dfs(root.right);
        int sum = left[0] + right[0] + root.val;
        if (left[0] + right[0] == root.val)
            return new int[]{sum, left[1] + right[1] + 1};
        return new int[]{sum, left[1] + right[1]};
    }

    public static void main(String[] args) throws Exception {
        TestRunner.run(P1973_CountNodesEqualtoSumofDescendants.class,
                "tests/trees/CountNodesEqualToSumOfDescendants.txt");
    }

}
