package com.example.programs;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class NaryUtils {

    public static Node build(String s) {
        s = s.trim();
        if (s.equals("[]") || s.isEmpty()) return null;
        String[] t = s.substring(1, s.length() - 1).split("\\s*,\\s*");
        Node root = new Node(Integer.parseInt(t[0]));
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);
        int i = 2;                                   // t[1] is the null after the root
        while (!q.isEmpty() && i < t.length) {
            Node parent = q.poll();
            while (i < t.length && !t[i].equals("null")) {
                Node child = new Node(Integer.parseInt(t[i]));
                parent.children.add(child);
                q.add(child);
                i++;
            }
            i++;                                     // skip the null that ends this group
        }
        return root;
    }

    public static String serialize(Node root) {
        if (root == null) return "[]";
        List<String> out = new ArrayList<>();
        out.add(String.valueOf(root.val));
        out.add("null");
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            for (Node c : n.children) {
                out.add(String.valueOf(c.val));
                q.add(c);
            }
            out.add("null");
        }
        int end = out.size();
        while (end > 0 && out.get(end - 1).equals("null")) end--;
        return "[" + String.join(",", out.subList(0, end)) + "]";
    }
}