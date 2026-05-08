package Leetcode_Questions;

public class Running_Sum {
    public static int[] runningSum(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }

        return prefix;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4};

        int[] res = runningSum(nums);

        for (int i : res) System.out.println(i);
    }
}
