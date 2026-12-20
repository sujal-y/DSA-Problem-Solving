public class Solution {
    //hashset one pass
    public boolean isValidSudoku(char[][] board) {
        //checks row
        for (int s = 0; s < 9; s++) {
            Set<Character> seen1 = new HashSet<>();
            for (int i = 0; i < 9; i++) {
                if (board[s][i] == '.') continue;
                if (seen1.contains(board[s][i])) return false;
                seen1.add(board[s][i]);
            }
            //check columns
            Set<Character> seen2 = new HashSet<>();
            for (int i = 0; i < 9; i++) {
                if (board[i][s] == '.') continue;
                if (seen2.contains(board[i][s])) return false;
                seen2.add(board[i][s]);
            }
            //checks 3x3 box
            Set<Character> seen3 = new HashSet<>();
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    int row = (s / 3) * 3 + i;
                    int col = (s % 3) * 3 + j;
                    if (board[row][col] == '.') continue;
                    if (seen3.contains(board[row][col])) return false;
                    seen3.add(board[row][col]);
                }
            }
        }

        return true;
    }
}