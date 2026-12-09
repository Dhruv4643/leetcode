class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;
        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (canShip(weights, days, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
    private boolean canShip(int[] weights,int days,int mid){
        int day=1;
        int capacity=0;
        for(int w:weights){
            if(capacity+w>mid){
                day++;
                capacity=w;
                if(day>days){
                return false;
                }
            }
            else{
                capacity+=w;
            }
            
        }
        return true;
    }
}