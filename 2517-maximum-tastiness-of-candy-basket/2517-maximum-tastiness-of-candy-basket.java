class Solution {
    public int maximumTastiness(int[] arr, int k) {
       Arrays.sort(arr);
       int n=arr.length;
       return binarySearch(arr,k,0,arr[n-1]-arr[0],0,n);
    
    }

    private boolean canplace(int[] arr,int k,int mid,int n){
            
            int count=1;
            int firstposition=arr[0];
            for(int i=0;i<n;i++){
                if(arr[i]-firstposition>=mid){
                    count++;
                    firstposition=arr[i];
            
                }
            }
        return count>=k;
    }
    private int binarySearch(int[] arr, int k, int left, int right, int ans,int n) {
        if (left > right) {
            return ans;
        }
        int mid = left + (right - left) / 2;
        if(canplace(arr, k, mid,n)) {
            return binarySearch(arr, k, mid + 1, right, mid,n);
        } else {
            return binarySearch(arr, k, left, mid - 1, ans,n);
        }
    }
}
