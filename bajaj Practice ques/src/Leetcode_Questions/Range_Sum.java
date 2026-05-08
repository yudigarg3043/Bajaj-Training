package Leetcode_Questions;
class NumArray {

    int[] prefix;

    public NumArray(int[] nums) {
        int n = nums.length;
        prefix = new int[n];
        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }
    }

    public int sumRange(int left, int right) {
        if (left == 0) {
            return prefix[right];
        } else {
            return (prefix[right] - prefix[left - 1]);
        }
    }
}

public class Range_Sum {
    public static void main(String[] args) {
        int[] nums = {-2, 0, 3, -5, 2, -1};
        int left = 0, right = 2;
        NumArray obj = new NumArray(nums);
        System.out.println(obj.sumRange(left, right));
    }
}
