import java.util.Scanner;
import java.util.Arrays;

public class SnakeGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] board = new int[5][5];

        System.out.println(board[0][0]);
        int[] snake = { 0, 0 };
        while (true) {
            board[snake[0]][snake[1]] = 0;
            try {

                int direction = sc.nextInt();

                if (direction == 8) {
                    snake[0]--;
                } else if (direction == 2) {
                    snake[0]++;
                } else if (direction == 4) {
                    snake[1]--;
                } else if (direction == 6) {
                    snake[1]++;
                }
                board[snake[0]][snake[1]] = 1;

                for (int i = 0; i < 5; i++) {
                    System.out.println(Arrays.toString(board[i]));
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Game Over! You hit the wall.");
                break;
            }

        }
    }
}