package com.example.programs;

/**
 * 28. Find the Index of the First Occurrence in a String (Easy)
 * https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
 *
 * Return the index of the first occurrence of needle in haystack,
 * or -1 if needle is not part of haystack.
 *
 * Approach: try every start position and compare character by character.
 * Time: O(n * m)   Space: O(1)
 * Follow-up: KMP brings this down to O(n + m).
 */
public class P28_ImplementstrStr {
	public int strStr(String haystack, String needle) {
		int n = haystack.length();
		int m = needle.length();
		for (int i = 0; i + m <= n; i++) {
			int j = 0;
			while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
				j++;
			}
			if (j == m) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P28_ImplementstrStr.class,
				"tests/strings/FindFirstOccurrenceInString.txt");
	}
}
