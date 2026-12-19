class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans="";
        for(int i=0;i<words.length;i++){
            ans=ans+words[i];
            System.out.println(ans);
            if(s.equals(ans)) return true;
            if(s.length()<ans.length() || !ans.equals(s.substring(0,ans.length())) ) return false;
        }
        return  false;
    }
}