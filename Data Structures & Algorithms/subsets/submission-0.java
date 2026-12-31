class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums.length == 0) {
            res.add(new ArrayList<>());
            return res;
        }

        List<Integer> firstList = new ArrayList<>();
        firstList.add(nums[0]);

        //res.add(firstList);
        List<List<Integer>> backtrack = subsets(Arrays.copyOfRange(nums, 1, nums.length));
        res.addAll(backtrack);
        for (List<Integer> sub : backtrack) {
            List<Integer> newSub = new ArrayList<>(sub);
            newSub.add(firstList.get(0));
            res.add(newSub);
        }
        return res;
    }
}
