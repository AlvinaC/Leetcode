package com.example.programs;
/**
 * 75. Sort Colors (Medium)
 * https://leetcode.com/problems/sort-colors/
 *
 * Sort an array of 0s, 1s and 2s in place, so that equal values are
 * adjacent and in the order 0, 1, 2, without using a library sort.
 *
 * Approach: Dutch national flag; three pointers split the array into
 * zeros | ones | unknown | twos and the scan shrinks the unknown part.
 * Time: O(n), one pass   Space: O(1)
 */
public class P75_SortColors {
	public void sortColors(int[] nums) {
		int low = 0;
		int mid = 0;
		int high = nums.length - 1;
		while (mid <= high) {
			if (nums[mid] == 0) {
				swap(nums, low++, mid++);
			} else if (nums[mid] == 1) {
				mid++;
			} else {
				swap(nums, mid, high--);
			}
		}
	}

	private void swap(int[] nums, int i, int j) {
		int tmp = nums[i];
		nums[i] = nums[j];
		nums[j] = tmp;
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P75_SortColors.class, "tests/arrays/SortColors.txt");
	}
}
