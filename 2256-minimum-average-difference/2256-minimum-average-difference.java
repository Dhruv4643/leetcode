class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long prefix[]= new long[n];
        long suffix[]= new long[n];
        int i=1;
        int j=n-2;
        prefix[0]=nums[0];
        suffix[n-1]=nums[n-1];
        while(i<n && j>=0){
            prefix[i]=prefix[i-1]+nums[i];
            suffix[j]=suffix[j+1]+nums[j];
            i++;
            j--;
        }
        long avg=Long.MAX_VALUE;
        int ans=0;
        for(int k=0;k<n;k++){
            long low=prefix[k]/(k+1);
            long high=0;
            if(k!=n-1){
                high=suffix[k+1]/(n-k-1);
            }
            long diff=Math.abs(low-high);
            if(diff<avg){
                avg=diff;
                ans=k;
            }

            
        }
        return ans;
    }
}