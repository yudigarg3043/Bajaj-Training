package Leetcode_Questions;

public class Water_And_Jug_Problem {
    public static boolean canMeasureWater(int x, int y, int target) {
        if (target > x + y) return false;
        if (target == 0) return true;

        return target % gcd(x, y) == 0;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        int x = 3, y = 5, target = 4;

        System.out.println(canMeasureWater(x, y, target));
    }
}
