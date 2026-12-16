class Solution {
    public int maximumTastiness(int[] arr, int k) {
       Arrays.sort(arr);
        int n=arr.length;
        int left=1;
        int right=arr[n-1]-arr[0];
        int ans=0;
        while(left<=right){
            int mid=left+(right-left)/2;
            int cows=1;
            int firstposition=arr[0];
            for(int i=0;i<n;i++){
                if(arr[i]-firstposition>=mid){
                    cows++;
                    firstposition=arr[i];
            
                }
            }
            if(cows>=k){
                ans=mid;
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return ans;
    }
}
