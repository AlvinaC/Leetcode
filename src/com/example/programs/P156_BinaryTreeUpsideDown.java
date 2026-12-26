package com.example.programs;

/*
Given the root of a binary tree, turn the tree upside down and return the new root.
You can turn a binary tree upside down with the following steps:
1. The original left child becomes the new root.
2. The original root becomes the new right child.
3. The original right child becomes the new left child.
The mentioned steps are done level by level. It is guaranteed that every right node has a sibling
 (a left node with the same parent) and has no children.


Sample Cases

• Example 1. Input root = [1, 2, 3, 4, 5] returns [4, 5, 2, null, null, 3, 1]
(the leftmost node 4 becomes the new root, with 5 as its left child and 2 as its right child).
• Example 2. Input root = [] returns [].
• Example 3. Input root = [1] returns [1].

Constraints

• Node count. The number of nodes in the tree is in the range [0, 10].
• Node values. 1 <= Node.val <= 10.
• Tree structure. Every right node in the tree has a sibling (a left node that shares the same parent)
and no children.

 */
public class P156_BinaryTreeUpsideDown {
    TreeNode node = null;
    public TreeNode upsideDownBinaryTree(TreeNode root) {
        dfs(root);
        return node;
    }

    private TreeNode dfs(TreeNode root) {
        if (root == null)
            return null;
        TreeNode oleft = dfs(root.left);
        TreeNode oright = dfs(root.right);
        if(oleft != null) {
            root.left = null;
            root.right = null;
            oleft.left = oright;
            oleft.right = root;
        }
        if(node == null)
            node = root;
        return root;
    }

    public static void main(String[] args) throws Exception {
        TestRunner.run(P156_BinaryTreeUpsideDown.class, "tests/trees/BinaryTreeUpsideDown.txt");
    }
}
