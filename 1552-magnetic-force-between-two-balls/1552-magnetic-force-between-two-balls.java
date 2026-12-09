class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n=position.length;
        int left=0;
        int right=position[n-1]-position[0];
        int ans=-1;
        while(left<=right){
            int mid= left+(right-left)/2;
            int balls=1;
            int fp=position[0];
            for(int i=0;i<n;i++){
                if(position[i]-fp>=mid){
                    balls++;
                    fp=position[i];
                }
            }
            if(balls>=m){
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