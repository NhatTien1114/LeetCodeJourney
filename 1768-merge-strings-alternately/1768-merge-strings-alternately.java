class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i = 0;
        int j = 0;
        StringBuffer result = new StringBuffer();

        while (i < word1.length() && j < word2.length()) {
            result.append(word1.charAt(i++));
            result.append(word2.charAt(j++));
        }

        if (i < word1.length()) {
            while (i < word1.length()) {
                result.append(word1.charAt(i++));
            }
        } else {
            while (j < word2.length()) {
                result.append(word2.charAt(j++));
            }
        }
        return result.toString();
    }
}