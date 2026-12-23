package com.example.programs;

/*
Given the root of a binary tree, find the largest subtree, which is also a Binary Search Tree (BST), where the largest means subtree has the largest number of nodes.
A Binary Search Tree (BST) is a tree in which all the nodes follow the below-mentioned properties:
• The left subtree values are less than the value of their parent (root) node's value.
• The right subtree values are greater than the value of their parent (root) node's value.
Note: A subtree must include all of its descendants.
java
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
Use code with caution.

Sample Cases

• Example 1. Input root = [10, 5, 15, 1, 8, null, 7] returns 3 (the subtree rooted at 5 with children 1 and 8 is the largest valid BST).
• Example 2. Input root = [4, 2, 7, 2, 3, 5, null, 2, null, null, null, null, null, 1] returns 2.

Constraints & Follow-up

• Node count. The number of nodes in the tree is in the range [0, 10^4].
• Node values. -10^4 <= Node.val <= 10^4.
• Follow-up. Can you figure out ways to solve it with O(n) time complexity?

 */
/*

Common Interview Follow-Ups

1. Return the root of the largest BST (not just its size). Instead of only tracking maxBstSize,
 pass a reference or track a bestRoot variable whenever count > maxBstSize, then return that
 TreeNode at the end.

2. Allow duplicate values (<= on the left or >= on the right). Standard BSTs require strict
inequality (left < root < right). If duplicates are allowed on the left (left <= root < right),
update your condition to root.val >= left[3] && root.val < right[2].

3. Node values can equal Integer.MIN_VALUE or Integer.MAX_VALUE. If a valid node holds Integer.MAX_VALUE,
root.val < Integer.MAX_VALUE fails when comparing against your sentinel. Fix this by using long bounds
(Long.MAX_VALUE / Long.MIN_VALUE) or adding an explicit isBst boolean flag to your return object.

4. Largest BST Subset (not contiguous Subtree). In LeetCode 333, a valid subtree must include all
descendants down to the leaves. A harder variant asks for the largest connected subset of nodes
starting at some root where you are allowed to prune invalid branches.

5. Sum instead of node count (LeetCode 1373). Maximum Sum BST in Binary Tree uses the exact same
 post-order tuple pattern, except you accumulate subtree sums instead of counting nodes and handle
  negative sums carefully (since an empty subtree has sum 0).
 */
public class P333_LargestBSTSubtree {
    public int largestBSTSubtree(TreeNode root) {
        int[] res = dfs(root);
        return res[0];
    }

    private int[] dfs(TreeNode root) {
        if (root == null)
            return new int[]{0, 0, Integer.MAX_VALUE, Integer.MIN_VALUE};//max,cur,min,max
        int[] left = dfs(root.left);
        int[] right = dfs(root.right);
        if (root.val > left[3] && root.val < right[2]) {
            int count = left[1] + right[1] + 1;
            int min = Math.min(left[2], root.val);
            int max = Math.max(right[3], root.val);
            return new int[]{count, count, min, max};
        } else
            return new int[]{Math.max(left[0], right[0]), 0, Integer.MIN_VALUE, Integer.MAX_VALUE};
    }

    public static void main(String[] args) throws Exception {
        TestRunner.run(P333_LargestBSTSubtree.class,
                "tests/trees/LargestBSTSubtree.txt");
    }
}
