class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(n, 1, k, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int n, int start, int k, List<Integer> tmp, List<List<Integer>> result) {
        if (tmp.size() == k) {
            result.add(new ArrayList<>(tmp));
            return;
        }
        
        for (int i = start; i <= n; i++) {
            tmp.add(i);
            backtrack(n, i + 1, k, tmp, result);
            tmp.remove(tmp.size() - 1);
        }
    }
}