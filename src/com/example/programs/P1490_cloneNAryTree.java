package com.example.programs;

import java.util.*;

public class P1490_cloneNAryTree {
    public Node cloneTree(Node root) {
        HashMap<Node, Node> map = new HashMap<>();
        return dfs(map, root);
    }

    private Node dfs(HashMap<Node, Node> map, Node root) {
        if (root == null)
            return null;
        if (map.containsKey(root))
            return map.get(root);
        Node n = new Node(root.val);
        map.put(root, n);
        if (!root.children.isEmpty())
            for (Node nbr : root.children) {
                n.children.add(dfs(map, nbr));
            }
        return n;
    }

    public static void main(String[] args) throws Exception {
        List<List<String>> cases = TestRunner.readCases("tests/trees/CloneNAryTree.txt");
        int pass = 0;
        for (int c = 0; c < cases.size(); c++) {
            String input = cases.get(c).get(0);
            String expected = NaryUtils.serialize(NaryUtils.build(input));

            Node root = NaryUtils.build(input);
            Node copy = new P1490_cloneNAryTree().cloneTree(root);

            boolean sameShape = expected.equals(NaryUtils.serialize(copy));
            boolean originalIntact = expected.equals(NaryUtils.serialize(root));
            boolean noSharedNodes = !sharesNode(root, copy);

            boolean ok = sameShape && originalIntact && noSharedNodes;
            if (ok) pass++;
            System.out.printf("%s case %d%s%n", ok ? "PASS" : "FAIL", c + 1,
                    ok ? "" : "\n   copy:     " + NaryUtils.serialize(copy)
                            + "\n   expected: " + expected
                            + (sameShape ? "" : "\n   -> copy has a different shape")
                            + (originalIntact ? "" : "\n   -> original tree was modified")
                            + (noSharedNodes ? "" : "\n   -> copy shares a node with the original"));
        }
        System.out.printf("%d/%d passed%n", pass, cases.size());
    }

    private static boolean sharesNode(Node original, Node copy) {
        Set<Node> originals = Collections.newSetFromMap(new IdentityHashMap<>());
        collect(original, originals);
        return anyIn(copy, originals);
    }

    private static void collect(Node n, Set<Node> into) {
        if (n == null) return;
        into.add(n);
        for (Node child : n.children) collect(child, into);
    }

    private static boolean anyIn(Node n, Set<Node> set) {
        if (n == null) return false;
        if (set.contains(n)) return true;
        for (Node child : n.children) {
            if (anyIn(child, set)) return true;
        }
        return false;
    }
}
