public class TicTacToe {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {

                System.out.println("Human Turn");

            } else {

                System.out.println("Computer Turn");
            }

            switchTurn();

            gameOver = true;
        }

        System.out.println("Game Over");
    }

    static void switchTurn() {

        isHumanTurn = !isHumanTurn;
    }
}