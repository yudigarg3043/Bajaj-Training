package Leetcode_Questions;
import java.util.*;

public class Two_Sum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) return new int[]{i, map.get(target - nums[i])};
            else map.put(nums[i], i);
        }
        return new int[]{-1};
    }

    public static void main(String[] args) {
        int[] nums = {2,7,11,15};
        int target = 9;

        int[] res = twoSum(nums, target);

        for (int i : res) System.out.println(i);
    }

}
