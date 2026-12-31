class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> res= new ArrayList<>();
        helper(s,"",0,res);
        return res;
        
    }
    public void helper(String s,String sub,int i,List<String> res){
        if(i==s.length()){
            res.add(sub);
            return;
        }
        char ch= s.charAt(i);
            if(Character.isLetter(ch)){
                // sub.append(Character.toLowerCase(ch));
                helper(s,sub+Character.toLowerCase(ch),i+1,res);
                // sub.deleteCharAt(sub.length()-1);
                // sub.append(Character.toUpperCase(ch));
                helper(s, sub+Character.toUpperCase(ch), i + 1, res);
                // sub.deleteCharAt(sub.length() - 1);
            }
            else{
                // sub.append(ch);
                helper(s,sub+ch,i+1,res);
                // sub.deleteCharAt(sub.length() - 1);
            }


    }
}