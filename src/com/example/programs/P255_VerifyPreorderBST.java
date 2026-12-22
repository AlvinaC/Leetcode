package com.example.programs;
/*

Problem statement

Given an array of unique integers preorder, return true if it is the correct preorder
 traversal sequence of a binary search tree, and false otherwise.

Examples

• Example 1: preorder = [5, 2, 1, 3, 6] → Output: true
	• This corresponds to a valid BST with root 5, left subtree [2, 1, 3], and right subtree [6].
• Example 2: preorder = [5, 2, 6, 1, 3] → Output: false
	• No valid binary search tree can produce this preorder traversal sequence.

Constraints

• 1 <= preorder.length <= 10⁴
• 1 <= preorder[i] <= 10⁴
• All the elements of preorder are unique.
 */
public class P255_VerifyPreorderBST {
    int index = 0;

    public boolean verifyPreorder(int[] preorder) {
        dfs(preorder, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return index == preorder.length;
    }

    private void dfs(int[] preorder, int minValue, int maxValue) {
        if(index == preorder.length || preorder[index] < minValue || preorder[index] > maxValue)
            return;
        int val = preorder[index];
        index++;
        dfs(preorder, minValue, val);
        dfs(preorder, val, maxValue);
    }

    public static void main(String[] args) throws Exception {
        TestRunner.run(P255_VerifyPreorderBST.class,
                "tests/trees/VerifyPreorderSequenceInBinarySearchTree.txt");
    }
}
