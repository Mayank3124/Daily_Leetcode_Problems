class Solution {
    StringBuilder str = new StringBuilder();
    public void helper( int idx){
        if(idx < 0) idx = 0;
        for(int i = idx; i < str.length() - 1; i++){
            int diff = (str.charAt(i) - str.charAt(i+1))%24;
            if(diff == -1 || diff == 1) {
                str.deleteCharAt(i);
                str.deleteCharAt(i);
                helper(i-1);
                break;
            }

        }
        
    }
    public String resultingString(String s) {
        str.append(s);
        helper(0);
        return str.toString();
        
    }
}