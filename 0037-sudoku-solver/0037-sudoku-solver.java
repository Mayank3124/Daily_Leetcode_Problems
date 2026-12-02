class Solution {
    List<int[]> list = new ArrayList<>();
    public void solveSudoku(char[][] board) {

        for(int i = 0; i < board.length; i++ ){
            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] == '.'){
                    list.add(new int[]{i,j});
                }
            }
        }

        helper(0,board);
        
    }
    public boolean helper(int idx, char[][] grid){
        if(idx == list.size()){
            return true;
        }
        int[] index = list.get(idx);

        for(int i = 1; i < 10; i++){
            char ch = (char)((int)'0' + i);
            if(check(index[0],index[1],ch,grid)){
                grid[index[0]][index[1]] = ch;
                if(helper(idx+1,grid)) return true;
                grid[index[0]][index[1]] = '.';
            }
        }
        return false;
    }

    public boolean check(int row, int col, char val, char[][] grid){

        for(int i = 0; i < 9; i++){
            if(grid[row][i] == val || grid[i][col] == val){
                return false;
            }
        }

        int n = row/3 * 3;
        int m = col/3 * 3;

        for(int i = n;i < n + 3; i++){
            for(int j = m; j < m + 3; j++){
                if(grid[i][j]==val){
                    return false;
                }
            }
        }
        return true;
    }

}