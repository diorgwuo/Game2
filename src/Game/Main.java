package Game;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Box box = new Box();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите длину карты");
        int lengthBox = scanner.nextInt();
        System.out.println("Введите ширину карты");
        int widthBox = scanner.nextInt();

        BoardRenderConsole render = new BoardRenderConsole(lengthBox,widthBox);
        box.setupDefaultEntityPosition(lengthBox,widthBox);
        System.out.println();
        render.renderBoard(box);
        scanner.nextLine();

        while (true) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                break;
            }

            box.move();
            render.renderBoard(box);

            System.out.print("\n");

            // Проверяем, осталась ли трава
            if (!box.hasGrassRemaining()) {
                System.out.println("Вся трава съедена! Игра завершена.");
                break;
            }

            if (!box.hasHerbivoreRemaining()) {
                System.out.println("\n=== Травоядный съеден! Игра завершена. ===");
                break;
            }
        }

        scanner.close();
    }
}
