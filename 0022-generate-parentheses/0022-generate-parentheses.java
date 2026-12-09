class Solution {
    List<String> ans = new ArrayList<>();
    public void back(int idx, int n, StringBuilder str){
        if(n==0){
            ans.add(str.toString());
            return;
        }

        for(int i = idx; i <= str.length(); i++){
            str.insert(i,"()");
            back(i+1, n-1, str);
            str.deleteCharAt(i);
            str.deleteCharAt(i);

        }
    }
    public List<String> generateParenthesis(int n) {

        back(1,n-1,new StringBuilder("()"));
        return ans;
    }
}