package com.example.programs;

import java.util.Arrays;

/**
 * 62. Unique Paths (Medium)
 * https://leetcode.com/problems/unique-paths/
 *
 * A robot starts at the top-left of an m x n grid and can only move right
 * or down. Return the number of unique paths to the bottom-right corner.
 *
 * Approach: dynamic programming, one row at a time. Each cell's count is
 * the count from above plus the count from the left.
 * Time: O(m * n)   Space: O(n)
 */
public class P62_UniquePaths {
	public int uniquePaths(int m, int n) {
		int[] dp = new int[n];
		Arrays.fill(dp, 1);
		for (int i = 1; i < m; i++) {
			for (int j = 1; j < n; j++) {
				dp[j] += dp[j - 1];
			}
		}
		return dp[n - 1];
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P62_UniquePaths.class, "tests/dp/UniquePaths.txt");
	}
}
