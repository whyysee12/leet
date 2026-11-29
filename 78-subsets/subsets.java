class Solution {
    public static void answer(List<Integer> ans, int[] nums, int index, List<List<Integer>> list) {
        if(index == nums.length) {
            list.add(new ArrayList<>(ans));
            return;
        }

        int num = nums[index];

        ans.add(num);
        answer(ans, nums, index + 1, list);

        ans.remove(ans.size() - 1);
        answer(ans, nums, index + 1, list);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        answer(new ArrayList<>(), nums, 0, list);
        return list;
    }
}