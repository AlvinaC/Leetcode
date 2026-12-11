package com.example.programs;

import java.util.*;

public class TreeUtils {
    public static TreeNode build(String s) {
        s = s.trim();
        if (s.equals("[]") || s.isEmpty() || s.equals("null")) return null;
        String[] t = s.substring(1, s.length() - 1).split("\\s*,\\s*");
        TreeNode root = new TreeNode(Integer.parseInt(t[0].trim()));
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < t.length) {
            TreeNode n = q.poll();
            if (i < t.length && !t[i].equals("null")) {
                n.left = new TreeNode(Integer.parseInt(t[i])); q.add(n.left);
            }
            i++;
            if (i < t.length && !t[i].equals("null")) {
                n.right = new TreeNode(Integer.parseInt(t[i])); q.add(n.right);
            }
            i++;
        }
        return root;
    }

    public static String serialize(TreeNode root) {
        if (root == null) return "[]";
        List<String> out = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();   // LinkedList allows null elements
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode n = q.poll();
            if (n == null) { out.add("null"); continue; }
            out.add(String.valueOf(n.val));
            q.add(n.left);
            q.add(n.right);
        }
        int end = out.size();
        while (end > 0 && out.get(end - 1).equals("null")) end--;
        return "[" + String.join(",", out.subList(0, end)) + "]";
    }
}