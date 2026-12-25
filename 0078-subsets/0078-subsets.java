class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> tmp = new ArrayList<>();
        
        Arrays.sort(nums);
        backtracking(nums, 0, result, tmp);
        return result;
    }

    private void backtracking(int[] nums, int start, List<List<Integer>> result, List<Integer> tmp) {
        result.add(new ArrayList<>(tmp));

        for (int i = start; i < nums.length; i++) {
            tmp.add(nums[i]);

            backtracking(nums, i + 1, result, tmp);

            tmp.remove(tmp.size() - 1);
        }
    }
}