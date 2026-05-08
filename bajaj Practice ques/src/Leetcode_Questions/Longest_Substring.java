package Leetcode_Questions;
import java.util.*;

public class Longest_Substring {
    public static int lengthOfLongestSubstring(String s) {
        int[] seen = new int[256];
        Arrays.fill(seen, -1);
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++){
            char c = s.charAt(right);

            if (seen[c] >= left) {
                left = seen[c] + 1;
            }

            seen[c] = right;

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(lengthOfLongestSubstring(s));
    }
}
