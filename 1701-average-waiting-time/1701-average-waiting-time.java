class Solution {
    public double averageWaitingTime(int[][] customers) {
        int n=customers.length;
        long arr[]= new long[n];
        long arr2[]= new long[n];
        arr[0]= customers[0][0]+customers[0][1];
        arr2[0]=arr[0]-customers[0][0];

        for(int i=1;i<n;i++){
            if(arr[i-1]<customers[i][0]){
                arr[i]=customers[i][0]+customers[i][1];
            }
            else{
                arr[i]=arr[i-1]+customers[i][1];
            }
            arr2[i]=arr[i]-customers[i][0];
        }
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=arr2[i];
        }
        return (double)sum/n;
    }
}