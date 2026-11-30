
class Solution {
    void getPerms(List<List<Integer>> res, int[] nums, int index) {
        if(index == nums.length) {
            List<Integer> list = new ArrayList<>();
            for(int num : nums) {
                list.add(num);
            }
            res.add(list);
            return;
        }

        for(int i = index; i < nums.length; i++) {
            swap(nums, index, i);
            getPerms(res, nums, index + 1);
            swap(nums, index, i);
        }
    }

    void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        getPerms(res, nums, 0);
        return res;
    }
}
