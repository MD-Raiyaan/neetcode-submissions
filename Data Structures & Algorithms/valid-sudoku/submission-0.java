class Solution {

    private boolean rowCheck(char[][] board,int i,int j){
        char target=board[i][j];
        for(int k=0;k<9;k++){
            if(k!=j && board[i][k]==target){
                return true;
            }
        }
        return false;
    }

    private boolean colCheck(char[][] board,int i,int j){
        char target=board[i][j];
        for(int k=0;k<9;k++){
            if(k!=i && board[k][j]==target){
                return true;
            }
        }
        return false;
    }

    private boolean boxCheck(char[][] board,int i,int j){
        int br=(i/3)*3;
        int bc=(j/3)*3;
        for(int row=br;row<br+3;row++){
           for(int col=bc;col<bc+3;col++){
               if(row!=i && col!=j && board[row][col]==board[i][j]){
                  return true;
               }
           }
        }
        return false;
    }

    public boolean isValidSudoku(char[][] board) {
         for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                 if(board[i][j]=='.'){
                    continue;
                 }else if(boxCheck(board,i,j) || rowCheck(board,i,j) || colCheck(board,i,j)){
                    return false;
                 }
            }
         }
         return true;
    }
}
