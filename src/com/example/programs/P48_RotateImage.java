package com.example.programs;

/**
 * 48. Rotate Image (Medium)
 * https://leetcode.com/problems/rotate-image/
 *
 * Rotate an n x n matrix 90 degrees clockwise, in place.
 *
 * Approach: transpose the matrix, then reverse each row.
 * Time: O(n^2)   Space: O(1)
 */
public class P48_RotateImage {
	public void rotate(int[][] matrix) {
		int n = matrix.length;

		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				int tmp = matrix[i][j];
				matrix[i][j] = matrix[j][i];
				matrix[j][i] = tmp;
			}
		}

		for (int[] row : matrix) {
			for (int l = 0, r = n - 1; l < r; l++, r--) {
				int tmp = row[l];
				row[l] = row[r];
				row[r] = tmp;
			}
		}
	}

	public static void main(String[] args) throws Exception {
		TestRunner.run(P48_RotateImage.class, "tests/arrays/RotateImage.txt");
	}
}
