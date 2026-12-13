
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        backtrack(nums, 0, new ArrayList<>(), result);

        return result;
    }

    public void backtrack(int[] nums, int i,
                          List<Integer> list,
                          List<List<Integer>> result) {

        
        if (i == nums.length) {
            result.add(new ArrayList<>(list));
            return;
        }

        
        list.add(nums[i]);
        backtrack(nums, i + 1, list, result);

        
        list.remove(list.size() - 1);

        
        backtrack(nums, i + 1, list, result);
    }
}
