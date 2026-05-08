package Leetcode_Questions;

public class sqrt {
    public static int mySqrt(int x) {
        int start=1, end=x, res=0;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(mid<=x/mid){
                res=mid;
                start=mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int x = 4;
        System.out.println(mySqrt(x));
    }
}
