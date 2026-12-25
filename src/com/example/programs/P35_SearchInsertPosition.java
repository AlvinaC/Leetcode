package com.example.programs;

/**
 * 35. Search Insert Position (Easy)
 * https://leetcode.com/problems/search-insert-position/
 *
 * Given a sorted array of distinct integers and a target, return the index
 * of the target if found, otherwise the index where it would be inserted
 * to keep the array sorted. Must run in O(log n).
 *
 * Approach: binary search for the first index whose value is >= target
 * (lower bound), using a half-open range [lo, hi).
 * Time: O(log n)   Space: O(1)
 */
public class P35_SearchInsertPosition {
	public int searchInsert(int[] nums, int target) {
		int lo = 0;
		int hi = nums.length;
		while (lo < hi) {
			int mid = lo + (hi - lo) / 2;
			if (nums[mid] < target) {
				lo = mid + 1;
			} else {
				hi = mid;
			}
		}
		return lo;
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P35_SearchInsertPosition.class,
				"tests/arrays/SearchInsertPosition.txt");
	}
}
