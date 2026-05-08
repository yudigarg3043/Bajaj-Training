package Leetcode_Questions;

public class Valid_Anagram {
    public static boolean isAnagram(String s, String t) {
        int[] arr = new int[26];

        for (char ch : s.toCharArray()) {
            arr[ch - 'a']++;
        }

        for (char ch : t.toCharArray()) {
            arr[ch - 'a']--;
        }

        for (int i : arr) {
            if (i != 0) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        String s = "anagram", t = "nagaram";
        System.out.println(isAnagram(s, t));
    }
}
