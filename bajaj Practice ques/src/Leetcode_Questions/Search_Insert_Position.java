package Leetcode_Questions;

public class Search_Insert_Position {
    public static int searchInsert(int[] nums, int target) {
        int a=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                a=i;
            }
        }
        if(a==-1){
            ++a;
            for(int i=0;i<nums.length;i++){
                if(target>nums[i]){
                    a++;
                }
            }
        }
        return a;
    }

    public static void main(String[] args) {
        int[] nums = {1,3,5,6};
        int target = 5;

        System.out.println(searchInsert(nums, target));
    }
}
