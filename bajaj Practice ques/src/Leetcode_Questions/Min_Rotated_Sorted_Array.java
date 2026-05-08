package Leetcode_Questions;

public class Min_Rotated_Sorted_Array {
    public static int findMin(int[] nums) {
        int st=0, end=nums.length-1;
        while(st<end){
            int mid=st+(end-st)/2;
            if(nums[mid]<nums[end]) end=mid;
            else st = mid+1;
        }
        return nums[st];
    }

    public static void main(String[] args) {
        int[] nums = {3,4,5,1,2};

        System.out.println(findMin(nums));
    }
}
