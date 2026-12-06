class Solution {
    
    public String resultingString(String s) {
        StringBuilder str = new StringBuilder(s);
        int idx = 0;
        while(idx < str.length()-1){
            int diff = (str.charAt(idx) - str.charAt(idx+1))%24;
            if(diff == -1 || diff == 1) {
                str.deleteCharAt(idx);
                str.deleteCharAt(idx);
                if(idx > 0) idx--;
            }else {
                idx++;
            }

        }
        return str.toString();
        
    }
}