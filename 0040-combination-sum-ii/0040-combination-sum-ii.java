class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> sub= new ArrayList<>();
        helper(nums,ans,sub,target,0);
        return ans;

        
    }
    public void helper(int[] nums,List<List<Integer>> ans,List<Integer> sub,int t,int i){
        if (t==0) {
            ans.add(new ArrayList<>(sub));
            return;
        }
        if (i==nums.length) {
            return;
        }

        if (nums[i] <= t) {
            sub.add(nums[i]);
            helper(nums,ans,sub,t-nums[i],i+1);
            sub.remove(sub.size()-1);
        }
        while(i+1<nums.length && nums[i]== nums[i+1]){
            i++;
        }
        helper(nums,ans,sub,t,i + 1);
       
    }
}