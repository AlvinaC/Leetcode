package com.example.programs;
/**
 * 8. String to Integer (atoi) (Medium)
 * https://leetcode.com/problems/string-to-integer-atoi/
 *
 * Convert a string to a 32-bit signed integer:
 * skip leading spaces, read an optional sign, read digits until a non-digit,
 * and clamp to the 32-bit signed range.
 *
 * Approach: a single left-to-right scan with an overflow check before
 * each digit is appended.
 * Time: O(n)   Space: O(1)
 */

public class P8_StringtoInteger {
	public int myAtoi(String s) {
		int i = 0;
		int n = s.length();

		while (i < n && s.charAt(i) == ' ') {
			i++;
		}

		int sign = 1;
		if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
			sign = s.charAt(i) == '-' ? -1 : 1;
			i++;
		}

		int result = 0;
		while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
			int digit = s.charAt(i) - '0';
			if (result > Integer.MAX_VALUE / 10
					|| (result == Integer.MAX_VALUE / 10 && digit > 7)) {
				return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
			}
			result = result * 10 + digit;
			i++;
		}
		return sign * result;
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P8_StringtoInteger.class, "tests/strings/StringToInteger.txt");
	}
}
