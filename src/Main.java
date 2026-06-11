public class Main {
    public static void main(String[] args) {
        char[][] board = {{'8', '3', '.', '.', '7', '.', '.', '.', '.'}, {'6', '.', '.', '1', '9', '5', '.', '.', '.'}, {'.', '9', '8', '.', '.', '.', '.', '6', '.'}, {'8', '.', '.', '.', '6', '.', '.', '.', '3'}, {'4', '.', '.', '8', '.', '3', '.', '.', '1'}, {'7', '.', '.', '.', '2', '.', '.', '.', '6'}, {'.', '6', '.', '.', '.', '.', '2', '8', '.'}, {'.', '.', '.', '4', '1', '9', '.', '.', '5'}, {'.', '.', '.', '.', '8', '.', '.', '7', '9'}};
        System.out.println(isValid(board));
    }

    public static boolean isValid(char[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int i = 0; i < 9; i++) {
                if (board[row][i] == '.') continue;
                for (int j = i + 1; j < 9; j++) {
                    if (board[row][i] == board[row][j]) return false;
                }
            }
        }

        for (int col = 0; col < 9; col++) {
            for (int i = 0; i < 9; i++) {
                if (board[i][col] == '.') continue;
                for (int j = i + 1; j < 9; j++) {
                    if (board[i][col] == board[j][col]) return false;
                }
            }
        }

        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {
                char[] cells = new char[9];
                int index = 0;
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        cells[index++] = board[boxRow * 3 + i][boxCol * 3 + j];
                    }
                }
                for (int i = 0; i < 9; i++) {
                    if (cells[i] == '.') continue;
                    for (int j = i + 1; j < 9; j++) {
                        if (cells[i] == cells[j]) return false;
                    }
                }
            }
        }

        return true;
    }
}