package com.example.programs;
/**
 * 38. Count and Say (Medium)
 * https://leetcode.com/problems/count-and-say/
 *
 * countAndSay(1) = "1"; each next term is the run-length encoding of the
 * previous one: say how many of each digit, in order ("21" -> "1211").
 *
 * Approach: build term by term; for each term, scan runs of equal digits
 * and append the run length followed by the digit.
 * Time: O(total length of all terms)   Space: O(length of the largest term)
 */
public class P38_CountandSay {
	public String countAndSay(int n) {
		String s = "1";
		for (int i = 2; i <= n; i++) {
			StringBuilder next = new StringBuilder();
			int j = 0;
			while (j < s.length()) {
				char c = s.charAt(j);
				int count = 0;
				while (j < s.length() && s.charAt(j) == c) {
					j++;
					count++;
				}
				next.append(count).append(c);
			}
			s = next.toString();
		}
		return s;
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P38_CountandSay.class, "tests/strings/CountAndSay.txt");
	}
}
