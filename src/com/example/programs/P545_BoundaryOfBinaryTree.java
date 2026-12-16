package com.example.programs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/*
The boundary of a binary tree is the concatenation of the root, the left boundary,
the leaves ordered from left-to-right, and the reverse order of the right boundary.
• Left boundary: The set of nodes defined by the following:
	• The root node's left child is in the left boundary. If the root does not have
	a left child, then the left boundary is empty.
	• If a node is in the left boundary and has a left child, then the left child
	is in the left boundary.
	• If a node is in the left boundary, has no left child, but has a right child,
	then the right child is in the left boundary.
	• The leftmost leaf is not in the left boundary.
• Right boundary: Defined similarly to the left boundary, except it uses the root's
right child and prefers the right child over the left child when descending (and excludes the rightmost leaf).
• Leaves: Nodes that do not have any children. For this problem, the root is not considered a leaf.
Given the root of a binary tree, return the values of its boundary.

Examples

• Example 1: root = [1, null, 2, 3, 4] → Output: [1, 3, 4, 2]
	• Left boundary is empty (root has no left child).
	• Right boundary goes 2 -> 4; since 4 is a leaf, the right boundary consists only of ``.
	• Leaves from left-to-right are ``.
	• Concatenating root + left + leaves + reverse right yields ``.
• Example 2: root = [1, 2, 3, 4, 5, 6, null, null, null, 7, 8, 9, 10] → Output: [1, 2, 4, 7, 8, 9, 10, 6, 3]
	• Left boundary: `` (4 is a leaf, so excluded).
	• Right boundary: `` (10 is a leaf, so excluded).
	• Leaves from left-to-right: ``.
	• Concatenating root + left + leaves + reverse right yields ``.

Constraints

• The number of nodes in the tree is in the range [1, 10⁴].
• -1000 <= Node.val <= 1000
 */

//considers values are distinct. If not track the nodes rather than values.
public class P545_BoundaryOfBinaryTree {
    public List<Integer> boundaryOfBinaryTree(TreeNode root) {
        List<Integer> lbn = new ArrayList<Integer>();
        List<Integer> rbn = new ArrayList<Integer>();
        List<Integer> leaves = new ArrayList<Integer>();
        dfs(root, lbn, rbn, leaves, null);
        Collections.reverse(rbn);
        List<Integer> res = new ArrayList<>();
        res.add(root.val);
        res.addAll(lbn);
        res.addAll(leaves);
        res.addAll(rbn);
        return res;
    }

    private void dfs(TreeNode root, List<Integer> lbn, List<Integer> rbn, List<Integer> leaves, TreeNode par) {
        if (root == null)
            return;
        if (par == null) {
            if (root.left != null && (root.left.left != null || root.left.right != null))
                lbn.add(root.left.val);
            if (root.right != null && (root.right.left != null || root.right.right != null))
                rbn.add(root.right.val);
        } else if (root.left == null && root.right == null) {
            leaves.add(root.val);
            return;
        } else {
            if (!lbn.isEmpty()) {
                Integer val = lbn.get(lbn.size() - 1);
                if (val.equals(root.val)) {
                    if (root.left != null) {
                        if (root.left.left != null || root.left.right != null)
                            lbn.add(root.left.val);
                    } else if (root.right.left != null || root.right.right != null)
                        lbn.add(root.right.val);
                }
            }

            if (!rbn.isEmpty()) {
                Integer val = rbn.get(rbn.size() - 1);
                if (val.equals(root.val)) {
                    if (root.right != null) {
                        if (root.right.left != null || root.right.right != null)
                            rbn.add(root.right.val);
                    } else if (root.left.left != null || root.left.right != null)
                        rbn.add(root.left.val);
                }
            }

        }
        dfs(root.left, lbn, rbn, leaves, root);
        dfs(root.right, lbn, rbn, leaves, root);
    }

    public static void main(String[] args) throws Exception {
        TestRunner.run(P545_BoundaryOfBinaryTree.class,
                "tests/trees/BoundaryOfBinaryTree.txt");
    }
}
