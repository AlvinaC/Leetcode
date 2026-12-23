package com.example.programs;

/**
 * 7. Reverse Integer (Medium)
 * https://leetcode.com/problems/reverse-integer/
 *
 * Reverse the digits of a signed 32-bit integer. If the reversed value
 * is outside the 32-bit signed range, return 0. No 64-bit integers allowed.
 *
 * Approach: peel off the last digit repeatedly and append it to the result,
 * checking before each append whether the result would overflow.
 * Time: O(log10 n)   Space: O(1)
 */

public class P7_ReverseInteger {
	public int reverse(int x) {
		int rev = 0;
		while (x != 0) {
			int digit = x % 10;   // keeps the sign in Java, so negatives work
			x /= 10;
			if (rev > Integer.MAX_VALUE / 10
					|| (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
				return 0;
			}
			if (rev < Integer.MIN_VALUE / 10
					|| (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
				return 0;
			}
			rev = rev * 10 + digit;
		}
		return rev;
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P7_ReverseInteger.class, "tests/math/ReverseInteger.txt");
	}
}
