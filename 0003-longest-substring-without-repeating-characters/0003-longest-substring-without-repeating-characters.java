class Solution {
    public int lengthOfLongestSubstring(String s) {
        Queue<Character> queue = new ArrayDeque<Character>();
        
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
        	char c = s.charAt(i);
        	while (queue.contains(c))
        		queue.poll();
        	queue.add(c);
        	max = Math.max(max, queue.size());
        }
        return max;
    }
}