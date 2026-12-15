import java.util.HashSet;

class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        for (int i = 0; i < 9; i++) {
            HashSet<Character> rowSet = new HashSet<>();
            HashSet<Character> colSet = new HashSet<>();
            HashSet<Character> boxSet = new HashSet<>();
            
            for (int j = 0; j < 9; j++) {
                
                // Row check
                if (board[i][j] != '.') {
                    if (!rowSet.add(board[i][j])) {
                        return false;
                    }
                }
                
                // Column check
                if (board[j][i] != '.') {
                    if (!colSet.add(board[j][i])) {
                        return false;
                    }
                }
                
                // Box check
                int rowIndex = 3 * (i / 3) + j / 3;
                int colIndex = 3 * (i % 3) + j % 3;
                
                if (board[rowIndex][colIndex] != '.') {
                    if (!boxSet.add(board[rowIndex][colIndex])) {
                        return false;
                    }
                }
            }
        }
        
        return true;
    }
}