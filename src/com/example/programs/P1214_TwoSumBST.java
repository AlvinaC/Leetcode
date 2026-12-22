package com.example.programs;

import java.util.Stack;
/*
Given the roots of two binary search trees, root1 and root2, and an integer target, return true if and only if there is a node in the first tree and a node in the second tree whose values sum up to a given integer target (i.e., node1.val + node2.val == target).

Examples

• Example 1: root1 =, root2 =, target = 5 → Output: true
	• 2 (from root1) + 3 (from root2) = 5.
• Example 2: root1 = [0, -10, 10], root2 = [5, 1, 7, 0, 2], target = 18 → Output: false
	• No pair of nodes—one from root1 and one from root2—adds up to 18.

Constraints

• The number of nodes in each tree is in the range [1, 5000].
• -10⁹ <= Node.val, target <= 10⁹

 */
public class P1214_TwoSumBST {
    public boolean twoSumBSTs(TreeNode root1, TreeNode root2, int target) {
        Stack<TreeNode> s1 = new Stack<>();
        Stack<TreeNode> s2 = new Stack<>();
        move(root1, s1);
        rmove(root2, s2);
        TreeNode a = next(s1);
        TreeNode b = rnext(s2);
        do {
            int sum = a.val + b.val;
            if (sum == target)
                return true;
            else if (sum > target) {
                b = rnext(s2);
            } else a = next(s1);
        } while (a != null && b != null);
        return false;
    }

    void move(TreeNode node, Stack<TreeNode> s) {
        TreeNode cur = node;
        while (cur != null) {
            s.push(cur);
            cur = cur.left;
        }
    }

    void rmove(TreeNode node, Stack<TreeNode> s) {
        TreeNode cur = node;
        while (cur != null) {
            s.push(cur);
            cur = cur.right;
        }
    }

    TreeNode next(Stack<TreeNode> s) {
        if(s.isEmpty())
            return null;
        TreeNode top = s.pop();
        move(top.right,s);
        return top;
    }

    TreeNode rnext(Stack<TreeNode> s) {
        if(s.isEmpty())
            return null;
        TreeNode top = s.pop();
        rmove(top.left,s);
        return top;
    }


    public static void main(String[] args) throws Exception {
        TestRunner.run(P1214_TwoSumBST.class,
                "tests/trees/TwoSumBSTs.txt");
    }
}
