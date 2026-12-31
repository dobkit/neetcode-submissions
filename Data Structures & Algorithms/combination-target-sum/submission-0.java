class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtrack(0, 0, nums, target, current, res);

        return res;
    }

    private void backtrack(int start
                            , int curSum
                            , int[] nums
                            , int target
                            , List<Integer> current
                            , List<List<Integer>> res) {
        if (curSum == target) {
            res.add(new ArrayList<>(current));
            return;
        }
        else if (curSum > target) return;

        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            curSum += nums[i];
            backtrack(i, curSum, nums, target, current, res);
            curSum -= nums[i];
            current.remove(current.size() - 1);
        }
    }
}
