package Leetcode_Questions;

public class Sort_colors {
    public static void sortColors(int[] nums) {
        for(int i=0;i<nums.length;i++){
            int min = i;
            for(int j=i+1;j<nums.length;j++){
                if(nums[min]>nums[j]) min=j;
            }
            if(i!=min){
                int temp = nums[i];
                nums[i] = nums[min];
                nums[min] = temp;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {2,0,2,1,1,0};
        sortColors(nums);
        for (int i : nums) System.out.println(i);
    }
}
