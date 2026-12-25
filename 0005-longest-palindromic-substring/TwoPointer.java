class Solution {
    public String longestPalindrome(String s) {
        int start = 0;
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            int len1 = lengthOfPalindromic(i, i, s);
            int len2 = lengthOfPalindromic(i, i + 1, s);

            int len = Math.max(len1, len2);
            if (len > max) {
                max = len;
                start = i - (len - 1) / 2;
            }
        }
        return s.substring(start, start + max);
    }

    private int lengthOfPalindromic(int left, int right, String s) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
}