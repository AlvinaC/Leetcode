package com.example.programs;
/**
 * 66. Plus One (Easy)
 * https://leetcode.com/problems/plus-one/
 *
 * A large integer is stored as an array of digits, most significant first.
 * Add one to it and return the resulting digits.
 *
 * Approach: walk from the last digit; a digit below 9 is incremented and we
 * are done, a 9 becomes 0 and the carry moves left. If every digit was 9,
 * the result is a 1 followed by zeros, one digit longer.
 * Time: O(n)   Space: O(1), or O(n) when the length grows
 */

public class P66_PlusOne {
	public int[] plusOne(int[] digits) {
		for (int i = digits.length - 1; i >= 0; i--) {
			if (digits[i] < 9) {
				digits[i]++;
				return digits;
			}
			digits[i] = 0;
		}
		int[] result = new int[digits.length + 1];
		result[0] = 1;
		return result;
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P66_PlusOne.class, "tests/arrays/PlusOne.txt");
	}
}
