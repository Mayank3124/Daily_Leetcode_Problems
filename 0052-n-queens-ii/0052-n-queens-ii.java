class Solution {
    int ans = 0;
    List<Integer> list = new ArrayList<>();
    public void back(int idx, int n){
        if(idx == n){
            for(int i = 0; i < n; i++){
                System.out.print(list.get(i));
            }
            System.out.println();
            ans++;
            return;
        }

        for(int i = 0; i < n; i++){
            if(check(i)){
                list.add(i);
                back(idx+1,n);
                list.remove(list.size()-1);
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
    public int totalNQueens(int n) {
        for(int i = 0; i < n; i++){
            list.add(i);
            back(1,n);
            list.remove(list.size()-1);
        }
        
        return ans;
    }

}