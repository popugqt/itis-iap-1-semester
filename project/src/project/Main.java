package project;

import ru.sevenasp.escapecodes.Color;

public class Main {
    public static void main(String[] args) {
        try {
            start();
        } finally {
            stop();
        }
    }

    public static void start() {
        Screen.enterAltScreen();

        while (true) {
            Tree tree = null;

            while (tree == null) {
                Screen.print("Выберите дерево:");
                Screen.print(String.format("1 - %sОбычная ёлка%s", Color.GREEN_FG, Color.RESET));
                Screen.print(String.format("2 - %sРозовая ёлка%s", Color.fgRgb(145, 19, 141), Color.RESET));
                Screen.print("0 - Выход");

                String choice = Screen.input("> ").trim();

                if ("1".equals(choice)) {
                    tree = new Yolka("Ёлка", 6, State.Normal);
                } else if ("2".equals(choice)) {
                    StealGiftInterface.Gift[] gifts = new StealGiftInterface.Gift[] {
                        new StealGiftInterface.Gift("Правый берец"),
                        new StealGiftInterface.Gift("Левый берец"),
                        new StealGiftInterface.Gift("Наушники")
                    };
                    tree = new PinkYolka("Розовая Ёлка", 6, State.Joy, gifts);
                } else if ("0".equals(choice)) {
                    Screen.clear();
                    return;
                } else {
                    Screen.clear();
                    Screen.print("Неверный выбор. Попробуйте снова.");
                }
            }

            new Game(tree);
            Screen.clear();
        }
    }

    public static void stop() {
        Screen.exitAltScreen();
    }
}