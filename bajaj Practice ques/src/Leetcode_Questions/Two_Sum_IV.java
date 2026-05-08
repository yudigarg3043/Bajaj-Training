package Leetcode_Questions;
import java.util.*;

public class Two_Sum_IV {
    Set<Integer> set;
    public boolean target(TreeNode root, int k) {
        if (root == null) return false;
        if (set.contains(k - root.val)) return true;
        set.add(root.val);
        return target(root.left, k) || target(root.right, k);
    }
    public boolean findTarget(TreeNode root, int k) {
        set = new HashSet<>();
        return target(root, k);
    }
}
