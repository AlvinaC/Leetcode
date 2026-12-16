package com.example.programs;


/**
 Given the root of a binary tree, return the maximum average value of a subtree of that tree.
 Answers within \(10^{-5}\) of the actual answer will be accepted.
 • A subtree of a tree is any node of that tree plus all its descendants.
 • The average value of a tree is the sum of its values, divided by the number of nodes in that tree.

 Examples

 • Example 1: root = → Output: 6.00000
 • Subtree rooted at 5: (5 + 6 + 1) / 3 = 4.0
 • Subtree rooted at 6: 6 / 1 = 6.0
 • Subtree rooted at 1: 1 / 1 = 1.0
 • The maximum average is 6.00000.
 • Example 2: root = [0, null, 1] → Output: 1.00000
 • Subtree rooted at 0: (0 + 1) / 2 = 0.5
 • Subtree rooted at 1: 1 / 1 = 1.0

 Constraints

 • The number of nodes in the tree is in the range [1, 10⁴], and 0 <= Node.val <= 10⁵.
 */
public class P1120_MaximumAverageSubtree {

    class Result {
        double sum;
        double max;
        int count;

        Result(double s, double m, int c) {
            sum = s;
            count = c;
            max = m;
        }
    }

    public double maximumAverageSubtree(TreeNode root) {
        return dfs(root).max;
    }

    private Result dfs(TreeNode root) {
        if (root == null)
            return new Result(0, 0, 0);
        Result left = dfs(root.left);
        Result right = dfs(root.right);
        int cnt = 1 + left.count + right.count;
        double sum = root.val + left.sum + right.sum;
        double avg = sum / cnt;
        Result res = new Result(sum, Math.max(left.max, Math.max(right.max, avg)), cnt);
        return res;
    }

    public static void main(String[] args) throws Exception {
        TestRunner.run(P1120_MaximumAverageSubtree.class,
                "tests/trees/MaximumAverageSubtree.txt");
    }
}