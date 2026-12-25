package com.example.programs;

import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class TestRunner {
    public static boolean sortInner = false;

    public static void run(Class<?> cls, String file) throws Exception {
        Method m = Arrays.stream(cls.getDeclaredMethods())
                .filter(x -> Modifier.isPublic(x.getModifiers()) && !Modifier.isStatic(x.getModifiers()))
                .findFirst().orElseThrow(() -> new IllegalStateException("No solution method found"));
        run(cls, m.getName(), file);
    }

    public static void run(Class<?> cls, String methodName, String file) throws Exception {
        Method m = Arrays.stream(cls.getDeclaredMethods())
                .filter(x -> x.getName().equals(methodName)).findFirst().orElseThrow();
        m.setAccessible(true);
        Class<?>[] pt = m.getParameterTypes();
        Type[] gt = m.getGenericParameterTypes();
        int pass = 0, total = 0;

        for (List<String> c : readCases(file)) {
            total++;
            Object sol = cls.getDeclaredConstructor().newInstance();   // fresh instance per case
            Object[] args = new Object[pt.length];
            for (int i = 0; i < pt.length; i++) args[i] = parse(c.get(i), pt[i], gt[i]);

            Object got = m.invoke(sol, args);
            Class<?> rt = m.getReturnType();
            if (rt == void.class) got = args[0];                        // in-place problems: check the mutated first arg
            Object exp = parse(c.get(pt.length), rt == void.class ? pt[0] : rt,
                    rt == void.class ? gt[0] : m.getGenericReturnType());

            //boolean ok = Objects.deepEquals(show(got), show(exp));
            //This accepts a difference under 1e-5, the same tolerance LeetCode uses.
            // Without it, 1.33333 in the test file would never match 1.3333333...
            boolean ok = (got instanceof Double && exp instanceof Double)
                    ? Math.abs((Double) got - (Double) exp) < 1e-5
                    : Objects.deepEquals(show(got), show(exp));
            if (ok) pass++;
            System.out.printf("%s case %d%s%n", ok ? "PASS" : "FAIL", total,
                    ok ? "" : "\n   got:      " + show(got) + "\n   expected: " + show(exp));
        }
        System.out.printf("%d/%d passed%n", pass, total);
    }

    // ---- reading cases: blocks separated by blank lines, '#' lines ignored
    static List<List<String>> readCases(String file) throws Exception {
        List<List<String>> cases = new ArrayList<>();
        List<String> cur = new ArrayList<>();
        for (String line : Files.readAllLines(Paths.get(file))) {
            line = line.trim();
            if (line.startsWith("#")) continue;
            if (line.isEmpty()) { if (!cur.isEmpty()) { cases.add(cur); cur = new ArrayList<>(); } }
            else cur.add(line);
        }
        if (!cur.isEmpty()) cases.add(cur);
        return cases;
    }

    // ---- parsing text into the parameter's type
    static Object parse(String s, Class<?> t, Type g) {
        if (t == TreeNode.class) return TreeUtils.build(s);
        if (t == int.class || t == Integer.class) return Integer.parseInt(s);
        if (t == long.class) return Long.parseLong(s);
        if (t == double.class) return Double.parseDouble(s);
        if (t == boolean.class || t == Boolean.class) return Boolean.parseBoolean(s);
        if (t == String.class) return s.replaceAll("^\"|\"$", "");
        if (t == int[].class) return ints(s);
        if (t == int[][].class) return ints2(s);
        if (t == String[].class) return strings(s);
        if (t == Node.class) return NaryUtils.build(s);
        if (t == List.class) {
            String inner = g.getTypeName();
            if (inner.contains("List<java.util.List<java.lang.Integer>>"))
                return Arrays.stream(ints2(s)).map(r -> Arrays.stream(r).boxed().collect(Collectors.toList()))
                        .collect(Collectors.toList());
            if (inner.contains("<java.lang.Integer>"))
                return Arrays.stream(ints(s)).boxed().collect(Collectors.toList());
        }
        throw new IllegalArgumentException("Unsupported type: " + g);
    }

    static int[] ints(String s) {
        s = s.replaceAll("[\\[\\]\\s]", "");
        return s.isEmpty() ? new int[0] : Arrays.stream(s.split(",")).mapToInt(Integer::parseInt).toArray();
    }

    static int[][] ints2(String s) {
        s = s.trim();
        s = s.substring(1, s.length() - 1).trim();               // drop outer [ ]
        if (s.isEmpty()) return new int[0][];
        return Arrays.stream(s.split("\\]\\s*,\\s*\\["))
                .map(TestRunner::ints).toArray(int[][]::new);
    }

    static String[] strings(String s) {
        s = s.trim();
        s = s.substring(1, s.length() - 1).trim();            // drop outer [ ]
        if (s.isEmpty()) return new String[0];
        return Arrays.stream(s.split("\\s*,\\s*"))
                .map(x -> x.replaceAll("^\"|\"$", ""))
                .toArray(String[]::new);
    }

    // ---- turn any result into a comparable string
    static String show(Object o) {
        if (o instanceof TreeNode || o == null) return TreeUtils.serialize((TreeNode) o);
        if (o instanceof int[]) return Arrays.toString((int[]) o);
        if (o instanceof int[][]) return Arrays.deepToString((int[][]) o);
        if (o instanceof Node) return NaryUtils.serialize((Node) o);
        if (sortInner && o instanceof List) {
            List<List<Integer>> copy = new ArrayList<>();
            for (Object x : (List<?>) o) {
                @SuppressWarnings("unchecked")
                List<Integer> inner = new ArrayList<>((List<Integer>) x);
                Collections.sort(inner);
                copy.add(inner);
            }
            return copy.toString();
        }
        return String.valueOf(o);
    }
}