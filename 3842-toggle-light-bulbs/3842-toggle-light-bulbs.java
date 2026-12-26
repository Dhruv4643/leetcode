class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int freq[]= new int[101];
        for(int i=0;i<bulbs.size();i++){
            freq[bulbs.get(i)]++;
        }
        List<Integer> res= new ArrayList<>();
        for(int i=1;i<101;i++){
            if(freq[i]%2==1){
                res.add(i);
            }
        }
        return res;
    }
}