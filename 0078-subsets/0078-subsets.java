class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        helper(0,res , nums, new ArrayList<>());
        return res;
    }
    public void helper(int i,List<List<Integer>> res,int[] nums,List<Integer> curr){
        res.add(new ArrayList<>(curr));
        for(int k=i;k<nums.length;k++){
            curr.add(nums[k]);
            helper(k+1,res,nums,curr);
            curr.remove(curr.size()-1);
        }
        
    }
}