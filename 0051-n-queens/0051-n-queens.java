class Solution {
    List<List<String>> ans = new ArrayList<>();
    List<String> order = new ArrayList<>();
    List<Integer> list = new ArrayList<>();
    StringBuilder str = new StringBuilder();
    public void back(int idx, int n){
        if(idx == n){
            ans.add(new ArrayList<>(order));
            return;
        }

        for(int i = 0; i < n; i++){
            if(check(i)){
                str.setCharAt(i,'Q');
                order.add(str.toString());
                str.setCharAt(i,'.');
                list.add(i);
                back(idx+1,n);
                list.remove(list.size()-1);
                order.remove(order.size()-1);
            }
        }
    }

    public boolean check(int idx){
        int n = list.size();
        for(int i = 0; i < n; i++){

            if(list.get(i) - (n - i) == idx || list.get(i) + (n - i) == idx || list.get(i) == idx) return false;
        }
        return true;
    }
    
    public List<List<String>> solveNQueens(int n) {
        for(int i = 0; i < n; i++){
            str.append('.');
        }
        back(0,n);
        
        return ans;
    }
}