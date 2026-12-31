package com.example.programs;
/**
 * 96. Unique Binary Search Trees (Medium)
 * https://leetcode.com/problems/unique-binary-search-trees/
 *
 * Return the number of structurally unique BSTs that store the values 1..n.
 *
 * Approach: dynamic programming. dp[i] is the count for i nodes; choose each
 * value as the root, so the left side uses root-1 nodes and the right side
 * uses i-root nodes: dp[i] = sum of dp[root-1] * dp[i-root].
 * (These are the Catalan numbers.)
 * Time: O(n^2)   Space: O(n)
 */
public class P96_UniqueBinarySearchTrees {
	public int numTrees(int n) {
		int[] dp = new int[n + 1];
		dp[0] = 1;
		dp[1] = 1;
		for (int nodes = 2; nodes <= n; nodes++) {
			for (int root = 1; root <= nodes; root++) {
				dp[nodes] += dp[root - 1] * dp[nodes - root];
			}
		}
		return dp[n];
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P96_UniqueBinarySearchTrees.class,
				"tests/dp/UniqueBinarySearchTrees.txt");
	}
}
