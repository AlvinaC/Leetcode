package com.example.programs;

import java.util.HashMap;
import java.util.Map;

/**
 * 1. Two Sum (Easy)
 * https://leetcode.com/problems/two-sum/
 *
 * Return the indices of the two numbers that add up to target.
 * Exactly one solution exists, and the same element can't be used twice.
 *
 * Approach: one pass with a hash map of value -> index; for each number,
 * look up its complement among the numbers already seen.
 * Time: O(n)   Space: O(n)
 */
public class P1_TwoSum {
	public int[] twoSum(int[] nums, int target) {
		Map<Integer, Integer> seen = new HashMap<>();
		for (int i = 0; i < nums.length; i++) {
			Integer j = seen.get(target - nums[i]);
			if (j != null) {
				return new int[]{j, i};
			}
			seen.put(nums[i], i);
		}
		return new int[0];
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P1_TwoSum.class, "tests/arrays/TwoSum.txt");
	}
}
