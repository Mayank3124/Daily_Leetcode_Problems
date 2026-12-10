class Solution {
    boolean[][] check ;
    public boolean back(int idx, int m, int n, char[][] board, String word){
        int i = board.length;
        int j = board[0].length;
        if(idx == word.length()){
            return true;
        }

        check[m][n] = true;

        int[][] dirs = {{0,1},{1,0},{0,-1},{-1,0}};

        for(int[] dir : dirs){
            int newM = m + dir[0];
            int newN = n + dir[1];
            if(newM >= 0 && newM < i && newN >= 0 && newN < j && !check[newM][newN] && board[newM][newN] == word.charAt(idx) && back(idx+1,newM,newN,board,word)){
                return true;
            }
        }
        check[m][n] = false;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        if(word.length() > board.length * board[0].length) return false;
        check = new boolean[board.length][board[0].length];

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] == word.charAt(0) && back(1,i,j,board,word)){
                    return true;
                }
            }
        }
        return false;
    }
}