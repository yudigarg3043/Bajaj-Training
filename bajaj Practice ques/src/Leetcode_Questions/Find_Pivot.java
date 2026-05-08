package Leetcode_Questions;

public class Find_Pivot {
    public static int pivotIndex(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            prefix[i] = prefix[i - 1] + nums[i - 1];
        }

        for (int i = 1; i < n + 1; i++) {
            if (prefix[n] - prefix[i] == prefix[i - 1]) return i - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {1,7,3,6,5,6};

        System.out.println(pivotIndex(nums));
    }
}
