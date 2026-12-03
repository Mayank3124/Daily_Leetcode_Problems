class Solution {
    List<List<String>> ans = new ArrayList<>();
    List<String> list =  new ArrayList<>();
    char[] ch ;
    public boolean check(StringBuilder s){
        int l = 0;
        int r = s.length() - 1;
        while(l < r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
    public void back(int idx){
        if(idx == ch.length){
            ans.add(new ArrayList<>(list));
            return ;
        }

        StringBuilder s = new StringBuilder();

        for(int i = idx; i < ch.length; i++){
            s.append(ch[i]);
            if(check(s)){
                list.add(s.toString());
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