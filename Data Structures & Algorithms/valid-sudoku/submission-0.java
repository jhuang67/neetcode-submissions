class Solution {
    public boolean isValidSudoku(char[][] board) {
        
    int[] hori;
    int[] vert;
      
    for (int i = 0; i < 9; i++){
        hori = new int [9];
        vert = new int [9];
        for (int j = 0; j < 9; j++){
            char hor = board[i][j];
            char ver = board[j][i];
            if (hor != '.'){
                int h = hor - '0';
                if (hori[h - 1] == 1){
                    return false;
                }
                hori[h - 1] = 1;
            }

            if (ver != '.'){
                int v = ver - '0';
                if (vert[v - 1] == 1){
                    return false;
                }
                vert[v -1] = 1;
            }
            
        }
    }


    return checkRows(board);
    
} 


    private boolean checkRows(char[][]board){
        for (int startRow = 0; startRow < 9; startRow+=3){
            for (int startCol = 0; startCol < 9; startCol+=3){
                int[] square = new int[9];

                for (int r = startRow; r < startRow + 3; r++){
                
                    for (int c = startCol; c < startCol + 3; c++){
                        char ch = board[r][c];

                        if (ch != '.'){
                            int d = ch - '0';

                            if (square[d - 1] == 1){
                                return false;
                            }       
                            square[d - 1] = 1;
                        }
                    }
                        

                }
            }
        }

        return true;
    }
}
