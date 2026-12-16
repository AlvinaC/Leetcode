package com.example.programs;

/*
Given the root of a binary tree, return the number of nodes where the value of the node is
equal to the sum of the values of its descendants.
• A descendant of a node x is any node that lies on a path going downward from x to some
leaf node (children, grandchildren, etc.—excluding x itself).
• If a node has no descendants (a leaf node), the sum of its descendants is considered to be 0.

Examples

• Example 1: root = [10, 3, 4, 2, 1] -> Output: 2
	• Node 10: descendants sum to 3 + 4 + 2 + 1 = 10 (Match)
	• Node 3: descendants sum to 2 + 1 = 3 (Match)
	• Nodes 4, 2, 1 are leaves (descendant sum is 0), none match.
• Example 2: root = [2, 3, null, 2, null] -> Output: 0
	• No node's value matches its descendant sum.
• Example 3: root = [0] -> Output: 1
	• Leaf node with value 0 equals its descendant sum of 0.

Constraints

• Number of nodes is in [1, 10⁵]
• 0 <= Node.val <= 10⁵ (Note: Total subtree sum can reach 10¹⁰, so use long in Java/C++ to
avoid integer overflow!)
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
