import java.util.*;;

class Solution36 {
    public boolean isValidSudoku(char[][] board) {
        return checkRow(board) && checkCol(board) && checkPad(board);
    }

    private boolean checkRow(char[][] board) {
        for (int i = 0; i < 9; i++) {
            Set<Character> set = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c != '.' && !set.add(c)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkCol(char[][] board) {
        for (int i = 0; i < 9; i++) {
            Set<Character> set = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                char c = board[j][i];
                if (c != '.' && !set.add(c)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkPad(char[][] board) {
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                if (!checkBlock(board, i, j)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkBlock(char[][] board, int row, int col) {
        Set<Character> set = new HashSet<>();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                char c = board[row + i][col + j];
                if (c != '.' && !set.add(c)) {
                    return false;
                }
            }
        }
        return true;
    }
}