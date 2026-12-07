import java.util.Scanner;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class SnakeGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<List<Integer>> board = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < 5; j++) {
                row.add(0);
            }
            board.add(row);
        }

        List<Integer> snake = new ArrayList<>(Arrays.asList(0, 0));

        while (true) {

            board.set(board.get(snake.get(0)).get(snake.get(1)), new ArrayList<>(Arrays.asList(0, 0, 0, 0, 0)));
            int direction = sc.nextInt();

            try {

                List<Integer> row = new ArrayList<>();

                if (direction == 8) {
                    snake.set(snake.get(0), snake.get(0) - 1);
                    System.out.println("up");

                } else if (direction == 2) {
                    snake.set(snake.get(0), snake.get(1) + 1);
                    System.out.println("down");

                } else if (direction == 4) {
                    snake.set(snake.get(0) - 1, snake.get(1));
                    System.out.println("left");

                    for (int i = 0; i < 5; i++) {
                        if (i == snake.get(0)) {
                            row.add(1);
                        } else {
                            row.add(0);
                        }
                    }

                } else if (direction == 6) {
                    snake.set(snake.get(0) + 1, snake.get(1));
                    System.out.println("right");

                    for (int i = 0; i < 5; i++) {
                        if (i == snake.get(0)) {
                            row.add(1);
                        } else {
                            row.add(0);
                        }
                    }
                }

                for (int i = 0; i < 5; i++) {
                    if (i == snake.get(0)) {
                        row.add(1);
                    } else {
                        row.add(0);
                    }
                }

                board.set(board.get(snake.get(0)).get(snake.get(1)), row);

                for (List<Integer> list : board) {
                    System.out.println(Arrays.toString(list.toArray()));
                }

            } catch (IndexOutOfBoundsException e) {
                System.out.println("Boundary Hit!!");
                break;
            }

        }

    }
}