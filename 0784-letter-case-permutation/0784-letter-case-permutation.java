class Solution {
    List<String> list = new ArrayList<>();
    char[] ch;
    public void back(int idx){
        while(idx < ch.length && ch[idx] >= '0' && ch[idx] <= '9'){
            idx ++;
        }
        if(idx == ch.length){
            list.add(new String(ch));
            return;
        }
        back(idx+1);
        ch[idx] = Character.toUpperCase(ch[idx]);
        back(idx+1);
        ch[idx] = Character.toLowerCase(ch[idx]);

    }
    public List<String> letterCasePermutation(String s) {
        ch = s.toLowerCase().toCharArray();
        back(0);
        return list;

    }
}