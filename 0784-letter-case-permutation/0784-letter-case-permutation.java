class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> res= new ArrayList<>();
        helper(s,new StringBuilder(),0,res);
        return res;
        
    }
    public void helper(String s,StringBuilder sub,int i,List<String> res){
        if(i==s.length()){
            res.add(sub.toString());
            return;
        }
        char ch= s.charAt(i);
            if(Character.isLetter(ch)){
                sub.append(Character.toLowerCase(ch));
                helper(s,sub,i+1,res);
                sub.deleteCharAt(sub.length()-1);
                sub.append(Character.toUpperCase(ch));
                helper(s, sub, i + 1, res);
                sub.deleteCharAt(sub.length() - 1);
            }
            else{
                sub.append(ch);
                helper(s,sub,i+1,res);
                sub.deleteCharAt(sub.length() - 1);
            }


    }
}