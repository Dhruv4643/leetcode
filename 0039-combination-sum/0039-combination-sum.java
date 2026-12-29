class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res= new ArrayList<>();
        List<Integer> sub= new ArrayList<>();
        helper(candidates,res,sub,target,0);
        return res;
    }
    public void helper(int[] nums,List<List<Integer>> ans,List<Integer> sub,int t,int i){
        if (t == 0) {
            ans.add(new ArrayList<>(sub));
            return;
        }
        if (i == nums.length) {
            return;
        }

        if (nums[i] <= t) {
            sub.add(nums[i]);
            helper(nums, ans, sub, t - nums[i], i);
            sub.remove(sub.size() - 1);
        }

        helper(nums, ans, sub, t, i + 1);
       
    }
}