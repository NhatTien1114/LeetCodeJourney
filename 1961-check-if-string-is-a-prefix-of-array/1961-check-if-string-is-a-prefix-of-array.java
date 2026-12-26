class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int start = 0;
        String tmp = "";

        for (String str : words) {
            tmp += str;

            if (tmp.length() > s.length())
                return false;

            if (tmp.equals(s))
                return true;

            int end = str.length();

            for (int i = 0; i < end; i++) {
                if (s.charAt(i + start) != str.charAt(i)) {
                    return false;
                }
            }

            start += end;
        }

        return false;
    }
}