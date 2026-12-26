package com.example.programs;

import java.util.ArrayList;
import java.util.List;

/**
 * 60. Permutation Sequence (Hard)
 * https://leetcode.com/problems/permutation-sequence/
 *
 * The set [1..n] has n! permutations. Listed in lexicographic order,
 * return the k-th one as a string.
 *
 * Approach: factorial number system. Each digit is chosen by dividing the
 * remaining (zero-based) k by the number of permutations of the remaining
 * positions, then removing that digit from the list of unused ones.
 * Time: O(n^2)   Space: O(n)
 */
public class P60_PermutationSequence {
	public String getPermutation(int n, int k) {
		int[] fact = new int[n];            // fact[i] = i!
		fact[0] = 1;
		for (int i = 1; i < n; i++) {
			fact[i] = fact[i - 1] * i;
		}

		List<Integer> digits = new ArrayList<>();
		for (int d = 1; d <= n; d++) {
			digits.add(d);
		}

		k--;                                 // zero-based rank
		StringBuilder sb = new StringBuilder();
		for (int i = n - 1; i >= 0; i--) {
			int idx = k / fact[i];
			sb.append(digits.remove(idx));
			k %= fact[i];
		}
		return sb.toString();
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P60_PermutationSequence.class, "tests/math/PermutationSequence.txt");
	}
}
