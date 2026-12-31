package com.example.programs;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
/*
Convert a Binary Search Tree to a sorted Circular Doubly-Linked List in place.
You can think of the left and right pointers as synonymous to the predecessor and
successor pointers in a doubly-linked list. For a circular doubly linked list, the
predecessor of the first element is the last element, and the successor of the last
element is the first element.
We want to do the transformation in place. After the transformation, the left
pointer of the tree node should point to its predecessor, and the right pointer
should point to its successor. You should return the pointer to the smallest element of the linked list.

Sample Cases

• Example 1. Input root = [4, 2, 5, 1, 3] returns [1, 2, 3, 4, 5] (circular doubly-linked list
starting at node 1).
• Example 2. Input root = [2, 1, 3] returns [1, 2, 3].

Constraints

• Node count. The number of nodes in the tree is in the range [0, 2000].
• Node values. -1000 <= Node.val <= 1000.
• Uniqueness. All the values of the tree are unique.

 */
public class P426_ConvertBSTDoublyLL {
    TreeNode head = null;
    TreeNode last = null;

    public TreeNode treeToDoublyList(TreeNode root) {
        dfs(root);
        if (last != null)
            last.right = head;
        if (head != null)
            head.left = last;
        return head;
    }

    private void dfs(TreeNode root) {
        if (root == null)
            return;
        dfs(root.left);
        root.left = last;
        if (last != null) {
            last.right = root;
        }
        last = root;
        if(head == null)
            head = last;
        dfs(root.right);
    }

    public static void main(String[] args) throws Exception {
        List<List<String>> cases =
                TestRunner.readCases("tests/trees/ConvertBSTToSortedDoublyLinkedList.txt");
        int pass = 0;
        for (int c = 0; c < cases.size(); c++) {
            TreeNode root = TreeUtils.build(cases.get(c).get(0));
            int[] expected = TestRunner.ints(cases.get(c).get(1));

            Set<TreeNode> originals = Collections.newSetFromMap(new IdentityHashMap<>());
            collect(root, originals);

            TreeNode head = new P426_ConvertBSTDoublyLL().treeToDoublyList(root);

            String problem = check(head, expected, originals);
            if (problem == null) pass++;
            System.out.printf("%s case %d%s%n", problem == null ? "PASS" : "FAIL", c + 1,
                    problem == null ? "" : "\n   " + problem);
        }
        System.out.printf("%d/%d passed%n", pass, cases.size());
    }

    private static void collect(TreeNode n, Set<TreeNode> into) {
        if (n == null) return;
        into.add(n);
        collect(n.left, into);
        collect(n.right, into);
    }

    // Returns null when the list is correct, otherwise a description of the problem.
    private static String check(TreeNode head, int[] expected, Set<TreeNode> originals) {
        if (expected.length == 0) {
            return head == null ? null : "expected null for an empty tree";
        }
        if (head == null) return "returned null";
        TreeNode cur = head;
        for (int i = 0; i < expected.length; i++) {
            if (!originals.contains(cur)) return "position " + i + " is not one of the original nodes";
            if (cur.val != expected[i]) return "position " + i + ": got " + cur.val + ", expected " + expected[i];
            if (cur.right == null || cur.right.left != cur) return "left and right links disagree at position " + i;
            cur = cur.right;
        }
        return cur == head ? null : "list is not circular after " + expected.length + " nodes";
    }
}
