package com.example.programs;
/**
 * 14. Longest Common Prefix (Easy)
 * https://leetcode.com/problems/longest-common-prefix/
 *
 * Return the longest common prefix of all strings in the array,
 * or "" if there is none.
 *
 * Approach: vertical scan; compare the same column across all strings and
 * stop at the first mismatch or the end of any string.
 * Time: O(S) where S is the total number of characters   Space: O(1)
 */
public class P14_LongestCommonPrefix {
	public String longestCommonPrefix(String[] strs) {
		String first = strs[0];
		for (int i = 0; i < first.length(); i++) {
			char c = first.charAt(i);
			for (int j = 1; j < strs.length; j++) {
				if (i == strs[j].length() || strs[j].charAt(i) != c) {
					return first.substring(0, i);
				}
			}
		}
		return first;
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P14_LongestCommonPrefix.class,
				"tests/strings/LongestCommonPrefix.txt");
	}
}
