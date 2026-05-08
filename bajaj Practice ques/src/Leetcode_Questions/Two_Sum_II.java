package Leetcode_Questions;

public class Two_Sum_II {
    public static int[] twoSum(int[] nums, int t) {
        int[] arr = new int[2];
        int i=0,j=nums.length-1;
        while(i<j){
            if(nums[i]+nums[j]==t){
                arr[0]=i+1;
                arr[1]=j+1;
                break;
            }
            else if(nums[i]+nums[j]>t) j--;
            else if(nums[i]+nums[j]<t) i++;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] numbers = {2,7,11,15};
        int target = 9;

        int[] res = twoSum(numbers, target);

        for (int i : res) System.out.println(i);
    }
}
