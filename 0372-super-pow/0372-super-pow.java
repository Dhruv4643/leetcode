class Solution {
    public int superPow(int a, int[] b) {
        int ans=1;
        a%=1337;
        for(int p:b){
            ans=(helper(ans,10)*helper(a,p))%1337;
        }
        return ans;
        
    }
    public int helper(int a,int p){
        if(p==0){
            return 1;
        }
        a%=1337;

        if(p%2==0){
            int half=helper(a,p/2);
            return (half*half)%1337;

        }
        else{
            return ((a%1337)*helper(a,p-1))%1337;
        }
    }
}