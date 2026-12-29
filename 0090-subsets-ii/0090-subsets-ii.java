class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        helper(0,false,res, nums, new ArrayList<>());
        return res;
    }
    public void helper(int i,boolean flag,List<List<Integer>> res,int[] nums,List<Integer> curr){
        if(i==nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        helper(i+1,false,res,nums,curr);
        if(i>0 && nums[i]==nums[i-1] && !flag) return;
            curr.add(nums[i]);
            helper(i+1,true,res,nums,curr);
            curr.remove(curr.size()-1);
            
    }
}


    