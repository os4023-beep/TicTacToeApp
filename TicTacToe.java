public class TicTacToe {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {

        initializeBoard();

        placeMove(0, 0, 'X');

        printBoard();
    }

    static void initializeBoard() {

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                board[row][col] = '-';
            }
        }
    }

    static void placeMove(int row, int col, char symbol) {

        board[row][col] = symbol;
    }

    static void printBoard() {

        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                System.out.print(board[row][col] + " ");
            }

            System.out.println();
        }
    }
}