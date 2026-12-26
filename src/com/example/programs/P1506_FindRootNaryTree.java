package com.example.programs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/*
You are given all the nodes of an N-ary tree as an array of Node objects, where each node
has a unique value. Return the root of the N-ary tree.
An N-ary tree can be serialized as represented in its level-order traversal where each group
 of children is separated by the null value. Note that the testing system constructs the tree
  and passes the list of all
 Node objects to your function in an arbitrary order.


Sample Cases

• Example 1. Input tree = [1, null, 3, 2, 4, null, 5, 6] returns the Node with value 1.
• Example 2. Input tree = [1, null, 2, 3, 4, 5, null, null, 6, 7, null, 8, null, 9, 10, null, null, 11, null, 12, null, 13, null, null, 14] returns the Node with value 1.

Constraints & Follow-up

• Total nodes. Between 1 and 5 * 10^4 nodes in the tree.
• Node values. Each node has a unique value between 1 and 5 * 10^4.
• Follow-up. Could you solve this problem in constant space complexity with a linear time runtime?

ans : use xor - if vals are unique
ans : if vals are not unique, still o(1) then, mutate values as -1. next iter, the one
which is not -1 is the root
 */
public class P1506_FindRootNaryTree {
    public Node findRoot(List<Node> tree) {
        int sum = 0;
        for (Node n : tree) {
            sum = sum ^ n.val;
            for (Node nbr : n.children)
                sum = sum ^ nbr.val;
        }
        for (Node n : tree) {
            if (n.val == sum)
                return n;
        }
        return null;
    }

    public static void main(String[] args) throws Exception {
        List<List<String>> cases = TestRunner.readCases("tests/trees/FindRootOfNAryTree.txt");
        Random random = new Random(42);
        int pass = 0;
        for (int c = 0; c < cases.size(); c++) {
            Node root = NaryUtils.build(cases.get(c).get(0));
            List<Node> nodes = new ArrayList<>();
            collect(root, nodes);
            Collections.shuffle(nodes, random);

            Node got = new P1506_FindRootNaryTree().findRoot(nodes);

            boolean ok = got == root;
            if (ok) pass++;
            System.out.printf("%s case %d%s%n", ok ? "PASS" : "FAIL", c + 1,
                    ok ? "" : "\n   got root value: " + (got == null ? "null" : got.val)
                            + "\n   expected:       " + root.val);
        }
        System.out.printf("%d/%d passed%n", pass, cases.size());
    }

    private static void collect(Node n, List<Node> into) {
        into.add(n);
        for (Node child : n.children) collect(child, into);
    }


}