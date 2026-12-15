package com.example.programs;


/**
 * 1120. Maximum Average Subtree (Medium)
 * https://leetcode.com/problems/maximum-average-subtree/
 * <p>
 * Return the maximum average value over all subtrees of the tree.
 * A subtree of a node is that node plus all its descendants.
 * Answers within 1e-5 of the true value are accepted.
 * <p>
 * Approach: dfs
 * Time: O(N)   Space: O(N)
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