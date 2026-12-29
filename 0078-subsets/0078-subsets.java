class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        helper(0,res , nums, new ArrayList<>());
        return res;
    }
    public List<List<Integer>> helper(int i,List<List<Integer>> res,int[] nums,List<Integer> curr){
        if(i==nums.length){
            res.add(new ArrayList<>(curr));
            return res;
        }
            curr.add(nums[i]);
            helper(i+1,res,nums,curr);
            curr.remove(curr.size()-1);
            helper(i+1,res,nums,curr);
        return res;
    }
}

