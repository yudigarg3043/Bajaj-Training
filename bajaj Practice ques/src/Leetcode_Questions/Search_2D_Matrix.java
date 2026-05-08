package Leetcode_Questions;

public class Search_2D_Matrix {
    public static boolean searchMatrix(int[][] a, int target) {
        int m = a.length, n= a[0].length, st=0,end=m*n-1;
        while(st<=end){
            int mid = st+(end-st)/2;
            int mid1 = a[mid/n][mid%n];
            if(target==mid1){
                return true;
            }
            else if(target<mid1){
                end=mid-1;
            }
            else{
                st=mid+1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        int target = 3;

        System.out.println(searchMatrix(matrix, target));
    }
}
