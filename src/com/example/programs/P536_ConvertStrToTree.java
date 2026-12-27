package com.example.programs;

/*
You need to construct a binary tree from a string consisting of parenthesis and integers.
The whole input represents a binary tree. It contains an integer followed by zero, one or
 two pairs of parenthesis. The integer represents the root's value and a pair of parenthesis
 contains a child binary tree with the same structure.
You always start to construct the left child node of the parent first if it exists.
 */
public class P536_ConvertStrToTree {
    int index = 0;

    public TreeNode str2tree(String s) {
        if (s == null || s.isEmpty())
            return null;
        return dfs(s);
    }

    //"4(2(3)(1))(6(5))"
    private TreeNode dfs(String s) {
        int no = 0;
        int sign = 1;
        if(s.charAt(index) == '-'){
            index++;
            sign = -1;
        }
        while(index<s.length() && Character.isDigit(s.charAt(index)))
        {
            no = no * 10 +(s.charAt(index) -'0');
            index++;
        }
        if(sign == -1)
            no = -no;
        TreeNode node = new TreeNode(no);
        if(index <s.length() && s.charAt(index) == '(')
        {
            index++;
            node.left = dfs(s);
            index++;//)
        }
        if(index <s.length() && s.charAt(index) == '(')
        {
            index++;
            node.right = dfs(s);
            index++;//)
        }
        return node;
    }

    public static void main(String[] args) throws Exception {
        TestRunner.run(P536_ConvertStrToTree.class,
                "tests/trees/ConstructBinaryTreeFromString.txt");
    }
}
