package com.example.programs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
/*
You are given an undirected tree with n nodes labeled 0 to n - 1 and an array of edges.
 You receive an array of query elements, where each query specifies a start node, an end node,
 and a target node. For each query, you must find the node along the simple path between start
 and end that minimizes the distance to the target node and return an array of these answers.

Examples

• Example 1: For n = 7, edges = [[0,1],[0,2],[0,3],[1,4],[2,5],[2,6]], and queries [[5,3,4],[5,3,6]],
the output is [0, 2]. Along the path 5 -> 2 -> 0 -> 3, node 0 is closest to node 4, and node 2 is
closest to node 6.
• Example 2: For n = 3, edges = [[0,1],[1,2]], and query [[0,1,2]], the output is [1] because
 node 1 is on the path 0 -> 1 and has a distance of 1 to node 2.

Constraints

• 1 ≤ n ≤ 1000, edges.length == n - 1, and 1 ≤ query.length ≤ 1000
• Node labels and query endpoints fall within 0 to n - 1, forming a valid tree.

 */
public class P2277_ClosestNodeToPathInTree {
    public int[] closestNode(int n, int[][] edges, int[][] query) {
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(i, new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            int from = edges[i][0];
            int to = edges[i][1];
            map.get(to).add(from);
            map.get(from).add(to);

        }

        HashMap<Integer, Integer> depth = new HashMap<>();
        dfs(depth, 0, 0, map, -1);
        int[] res = new int[query.length];
        for (int i = 0; i < query.length; i++) {
            int lca1 = lca(query[i][0], query[i][1], 0, map,-1);
            int lca2 = lca(query[i][0], query[i][2], 0, map,-1);
            int lca3 = lca(query[i][1], query[i][2], 0, map,-1);
            int d1 = depth.get(lca1);
            int d2 = depth.get(lca2);
            int d3 = depth.get(lca3);
            int mind = Math.max(d1, Math.max(d2, d3));
            if (mind == d1)
                res[i] = lca1;
            else if (mind == d2)
                res[i] = lca2;
            else if (mind == d3)
                res[i] = lca3;
        }
        return res;
    }

    private int lca(int a, int b, int root, HashMap<Integer, List<Integer>> map, int par) {
        if (root == a || root == b)
            return root;
        int one = -1;
        int two = -1;
        if (map.get(root) == null)
            return -1;
        for (Integer nbr : map.get(root)) {
            if(nbr == par)
                continue;
            int res = lca(a, b, nbr, map, root);
            if (one == -1)
                one = res;
            else if (two == -1)
                two = res;
        }
        if (one != -1 && two != -1)
            return root;
        return one != -1 ? one : two;
    }

    private void dfs(HashMap<Integer, Integer> depth, int root, int d, HashMap<Integer, List<Integer>> map, int parent) {
        if (!depth.containsKey(root))
            depth.put(root, d);
        if (!map.containsKey(root))
            return;
        for (Integer nbr : map.get(root)) {
            if (nbr != parent)
                dfs(depth, nbr, d + 1, map, root);
        }
    }

    public static void main(String[] args) throws Exception {
        TestRunner.run(P2277_ClosestNodeToPathInTree.class,
                "tests/trees/ClosestNodeToPathInTree.txt");
    }
}
