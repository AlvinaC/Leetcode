package com.example.programs;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
/*
Given the root of a binary tree, collect a tree's nodes as if you were doing this:
1. Collect all the leaf nodes.
2. Remove all the leaf nodes.
3. Repeat until the tree is empty.
Return a list of lists of integers representing the collected leaf values at each step.

Examples

• Example 1: root = [1, 2, 3, 4, 5] → Output: [[4, 5, 3], [2], [1]]
	• First, leaves 4, 5, and 3 are collected and removed, leaving [1, 2].
	• Next, leaf 2 is collected and removed, leaving [1].
	• Finally, leaf 1 is collected and removed, leaving an empty tree.
	• (Note: Within each inner list, nodes can be ordered from left to right or any
	valid order accepted by the judge—typically left-to-right).
• Example 2: root = [1] → Output: [[1]]

Constraints

• The number of nodes in the tree is in the range [1, 100].
• -100 <= Node.val <= 100
 */

public class P366_FindLeavesOfBinaryTree {
    public List<List<Integer>> findLeaves(TreeNode root) {
        TreeMap<Integer, List<Integer>> map = new TreeMap<>();
        int val = dfs(root, map, 0);
        List<List<Integer>> res = new ArrayList<>();
        for(Integer key : map.keySet())
        {
            res.add(map.get(key));
        }
        return res;
    }

    private int dfs(TreeNode root, TreeMap<Integer, List<Integer>> map, int i) {
        if (root.left == null && root.right == null) {
            if (!map.containsKey(i))
                map.put(i, new ArrayList<Integer>());
            map.get(i).add(root.val);
            return i + 1;
        }
        int left = root.left != null ? dfs(root.left, map, i) : -1;
        root.left = null;
        int right = root.right != null ? dfs(root.right, map, i) : -1;
        root.right = null;
        int node_level = Math.max(left, right);
        if (node_level != -1) {
            if (!map.containsKey(node_level))
                map.put(node_level, new ArrayList<Integer>());
            map.get(node_level).add(root.val);
            return node_level+1;
        }
        else return i+1;
    }

    public static void main(String[] args) throws Exception {
        TestRunner.sortInner = true;
        TestRunner.run(P366_FindLeavesOfBinaryTree.class,
                "tests/trees/FindLeavesOfBinaryTree.txt");
    }
}
