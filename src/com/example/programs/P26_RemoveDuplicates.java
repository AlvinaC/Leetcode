package com.example.programs;

import java.util.Arrays;
import java.util.List;

/**
 * 26. Remove Duplicates from Sorted Array (Easy)
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 *
 * Remove duplicates in place from a sorted array so each value appears once,
 * keeping the relative order. Return k, the number of unique values; the
 * first k elements of nums must hold them.
 *
 * Approach: two pointers; one reads, one marks where the next unique value goes.
 * Time: O(n)   Space: O(1)
 */
public class P26_RemoveDuplicates {
	public int removeDuplicates(int[] nums) {
		int k = 1;
		for (int i = 1; i < nums.length; i++) {
			if (nums[i] != nums[k - 1]) {
				nums[k++] = nums[i];
			}
		}
		return k;
	}

	/*
	This problem is checked differently from the others. The method returns k,
	 but the judge also checks that the first k elements of the array were rewritten in
	 place. The standard runner only compares the return value, so this class gets its own small main.
	 */
	public static void main(String[] args) throws Exception {
		List<List<String>> cases =
				TestRunner.readCases("tests/arrays/RemoveDuplicatesFromSortedArray.txt");
		int pass = 0;
		for (int c = 0; c < cases.size(); c++) {
			int[] nums = TestRunner.ints(cases.get(c).get(0));
			int[] expected = TestRunner.ints(cases.get(c).get(1));

			int k = new P26_RemoveDuplicates().removeDuplicates(nums);

			boolean ok = k == expected.length
					&& Arrays.equals(Arrays.copyOf(nums, k), expected);
			if (ok) pass++;
			System.out.printf("%s case %d%s%n", ok ? "PASS" : "FAIL", c + 1,
					ok ? "" : "\n   got:      k=" + k + " "
							+ Arrays.toString(Arrays.copyOf(nums, Math.max(0, Math.min(k, nums.length))))
							+ "\n   expected: k=" + expected.length + " " + Arrays.toString(expected));
		}
		System.out.printf("%d/%d passed%n", pass, cases.size());
	}
}
