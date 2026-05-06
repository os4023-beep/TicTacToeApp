import java.util.Random;

public class TicTacToe {

    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    static char computerSymbol = 'O';

    public static void main(String[] args) {

        computerMove();

        printBoard();
    }

    static void computerMove() {

        Random random = new Random();

        int row;
        int col;

        while (true) {

            int slot = random.nextInt(9) + 1;

            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            if (board[row][col] == '-') {

                board[row][col] = computerSymbol;

                break;
            }
        }
    }

    static void printBoard() {

        for (int r = 0; r < 3; r++) {

            for (int c = 0; c < 3; c++) {

                System.out.print(board[r][c] + " ");
            }

            System.out.println();
        }
    }
}