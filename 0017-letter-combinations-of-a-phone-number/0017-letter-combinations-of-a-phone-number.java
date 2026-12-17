class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res= new ArrayList<>();
        helper(digits,0,"",res);
        return res;
    }
    public List<String> helper(String digits,int i,String ans,List<String> res){
        if(i==digits.length()){
            res.add(ans);
            return res;
        }
        String[] arr={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        String str=arr[digits.charAt(i)-'0'];
        for(int j=0;j<str.length();j++){
            helper(digits,i+1,ans+str.charAt(j),res);
        }
        return res;
    }
}