class Solution {
    List<List<String>> ans = new ArrayList<>();
    List<String> list =  new ArrayList<>();
    char[] ch ;
    public boolean check(String s){

        for(int i = 0; i < s.length()/2; i++){
            if(s.charAt(i) != s.charAt(s.length()-1-i)) return false;
        }
        return true;
    }
    public void back(int idx){
        if(idx == ch.length){
            ans.add(new ArrayList<>(list));
            return ;
        }

        String s = "";

        for(int i = idx; i < ch.length; i++){
            s = s + ch[i];
            if(check(s)){
                list.add(s);
                back(i+1);
                list.remove(list.size()-1);
            }
        }

    }

    public List<List<String>> partition(String s) {
        ch = s.toCharArray();
        back(0);
        return ans;
    }
}