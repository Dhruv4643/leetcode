class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        int[] nums={1,2,3,4,5,6,7,8,9};
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> sub= new ArrayList<>();
        helper(nums,ans,sub,n,0,k);
        return ans;
    }
    public void helper(int[] nums,List<List<Integer>> ans,List<Integer> sub,int t,int i,int k){
        if (sub.size()==k && t==0) {
            ans.add(new ArrayList<>(sub));
            return;
        }
        if(sub.size()>=k || i==nums.length || nums[i]>t) return;
        sub.add(nums[i]);
        helper(nums,ans,sub,t-nums[i],i+1,k);
        sub.remove(sub.size()-1);
        helper(nums,ans,sub,t,i + 1,k);
       
    }
}