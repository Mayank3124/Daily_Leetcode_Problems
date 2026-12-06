class Solution {
    public String helper(StringBuilder str, int idx){
        if(idx < 0) idx = 0;
        for(int i = idx; i < str.length() - 1; i++){
            int diff = (str.charAt(i) - str.charAt(i+1))%24;
            if(diff == -1 || diff == 1) {
                str.deleteCharAt(i);
                str.deleteCharAt(i);
                return helper(str,i-1);
            }

        }
        return str.toString();
    }
    public String resultingString(String s) {

        return helper(new StringBuilder(s),0);
        
    }
}