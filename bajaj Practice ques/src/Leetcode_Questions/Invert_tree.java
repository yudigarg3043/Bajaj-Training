package Leetcode_Questions;

public class Invert_tree {
    private TreeNode helper(TreeNode root) {
        if (root == null) return root;

        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        helper(root.left);
        helper(root.right);

        return root;
    }

    public TreeNode invertTree(TreeNode root) {
        if (root == null) return root;
        return helper(root);
    }
}
