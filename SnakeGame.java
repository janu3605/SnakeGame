import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class SnakeGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<List<List<Integer>>> list = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            list.add(new ArrayList<>());
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                List<Integer> idx = new ArrayList<>();
                // idx.add(i);
                // idx.add(j);
                idx.add(0);
                list.get(i).add(idx);
            }
        }
        List<Integer> snake = new ArrayList<>(Arrays.asList(0, 0));

        while (true) {

            int x = snake.get(0);
            int y = snake.get(1);
            int dir = sc.nextInt();
            System.out.println("snake1 " + x + " " + y);

            System.out.println("DIrection " + dir);

            if (dir == 8) {
                snake.set(snake.get(0) - 1, snake.get(1));
            } else if (dir == 4) {
                snake.set(snake.get(0), snake.get(1) - 1);
            } else if (dir == 2) {
                snake.set(snake.get(0) + 1, snake.get(1));
            } else if (dir == 6) {
                snake.set(snake.get(0), snake.get(1) + 1);
            }

            int X = snake.get(0);
            int Y = snake.get(1);
            System.out.println("snake2 " + X + " " + Y);

            if (x == X) {
                for (int i = 0; i < 5; i++) {
                    if (i == Y) {
                        list.get(X).set(i, new ArrayList<>(Arrays.asList(1)));
                    } else {
                        list.get(X).set(i, new ArrayList<>(Arrays.asList(0)));
                    }
                }
            } else if (y == Y) {
                for (int i = 0; i < 5; i++) {
                    if (i == X) {
                        list.get(i).set(Y, new ArrayList<>(Arrays.asList(1)));
                    } else {
                        list.get(i).set(Y, new ArrayList<>(Arrays.asList(0)));
                    }
                }
            }

            for (int i = 0; i < 5; i++) {
                System.out.println(list.get(i));
            }
        }

    }
}