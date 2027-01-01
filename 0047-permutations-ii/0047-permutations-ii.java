

class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans= new ArrayList<>();
        helper(nums,0,ans);
        return ans;
    }
    public void helper(int[] nums,int idx,List<List<Integer>> res){
        
        if(idx==nums.length){
            List<Integer> sub= new ArrayList<>();
            for(int j=0;j<nums.length;j++){
                sub.add(nums[j]);
            }
            res.add(sub);
            return;
        }
        Set<Integer> use= new HashSet<>();
        for(int i=idx;i<nums.length;i++){
            if(use.contains(nums[i])){
                continue;
            }
            use.add(nums[i]);
            swap(nums,idx,i);
            helper(nums,idx+1,res);
            swap(nums,idx,i);
        }
        
    }
     public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}