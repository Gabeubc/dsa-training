class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(char[] row:board){
            if(!isValidSuite(row)) return false;
        }
        int rLen=board.length;
        int cLen=board[0].length;
        for(int i=0; i<cLen; i++){
            Set<Character> set=new HashSet<>();
            for(int j=0; j<rLen; j++){
                if('.'!=board[j][i] && !set.add(board[j][i])) return false;
            }
        }
        for(int i=0; i<rLen; i+=3){
            for(int j=0; j<cLen; j+=3){
                if(!isValidBox(board, i, j, i+3, j+3)) return false;
            }
        }
        return true;
    }

    public boolean isValidSuite(char[] board){
        Set<Character> rowSet=new HashSet<>();
        for(char c:board){
            if('.'!=c && !rowSet.add(c)) return false;
        }
        return true;
    }
    
    public boolean isValidBox(char[][] box, int rStart, int cStart, int rLen, int cLen){
        Set<Character> boxSet=new HashSet<>();
        for(int i=rStart; i<rLen; i++){
            for(int j=cStart; j<cLen; j++){
                if('.'!=box[i][j] && !boxSet.add(box[i][j])) return false;
            }
        }
        return true;
    }
}
