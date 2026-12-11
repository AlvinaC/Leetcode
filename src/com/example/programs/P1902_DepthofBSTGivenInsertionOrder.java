package com.example.programs;

import java.util.TreeMap;
/*
You are given a 0-indexed integer array order of length n, which is a permutation of integers
from 1 to n representing the sequence in which values are inserted into a Binary Search Tree (BST):
• order[0] becomes the root of the BST (at depth 1).
• Every subsequent element is inserted as a leaf under an existing node following standard
BST rules (smaller values go left, larger values go right).
• Return the depth of the resulting BST—defined as the number of nodes along the longest
path from the root down to the farthest leaf.
 */

public class P1902_DepthofBSTGivenInsertionOrder {
    class TreeNode {
        int val;
        int depth = 0;
        TreeNode left;
        TreeNode right;

        TreeNode(int val, int d) {
            this.val = val;
            this.depth = d;
        }
    }

    static void main() {
        P1902_DepthofBSTGivenInsertionOrder obj = new P1902_DepthofBSTGivenInsertionOrder();
        int[] t1 = new int[]{4, 2, 6, 1, 3, 5, 7};
        int[] t2 = new int[]{1, 2, 3, 4, 5};
        int[] t3 = new int[]{5, 4, 3, 2, 1};
        int[] t4 = new int[]{3, 1, 4, 2};
        int depth = 0;
        /*DepthofBSTGivenInsertionOrder.TreeNode root = obj.new TreeNode(t4[0], 0);
        for (int i = 1; i < t4.length; i++) {
            depth = Math.max(obj.insert(t4[i], root, 0), depth);
        }*/
        depth = getDepth(t4);
        System.out.println(depth);
    }

    //O(nlogn)
    private static int getDepth(int[] a) {
        int max = 0;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int i = 0; i < a.length; i++) {
            Integer lower = map.lowerKey(a[i]);
            Integer higher = map.higherKey(a[i]);
            int depth_lower = lower == null ? 0 : map.get(lower);
            int depth_higher = higher == null ? 0 : map.get(higher);
            map.put(a[i], Math.max(depth_higher, depth_lower) + 1);
            max = Math.max(max,map.get(a[i]));
        }
        return max;
    }
    //O(n^2)
    private int insert(int i, TreeNode root, int d) {
        if (i > root.val) {
            if (root.right == null) {
                root.right = new TreeNode(i, d + 1);
                return d + 1;
            } else
                return insert(i, root.right, d + 1);
        } else {
            if (root.left == null) {
                root.left = new TreeNode(i, d + 1);
                return d + 1;
            } else
                return insert(i, root.left, d + 1);
        }
    }
}


