import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private static Scanner scr = new Scanner(System.in);
    private static String clearScreenSymbols = "\n".repeat(32);
    private static String coolSymbols = "*".repeat(10);
    private static Player player;

    private static void restart(String message, Runnable action) {
        pause(message);
        action.run();
    }

    private static void pause(String message) {
        System.out.printf("%s%n%nНажмите на клавишу Enter для продолжения...", message);
        scr.nextLine();
    }

    private static void clear() {
        System.out.print(clearScreenSymbols);
    }

    private static int getInt() {
        while (true) {
            try {
                return Integer.parseInt(scr.nextLine().strip());
            } catch (NumberFormatException e) {
                System.out.printf("Введите целое число%n> ");
            }
        }
    }

    private static double getDouble() {
        while (true) {
            try {
                return Double.parseDouble(scr.nextLine().strip().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.printf("Введите число%n> ");
            }
        }
    }

    public static void main(String[] args) {
        boolean isStopped = false;

        showBanner();
        initPlayer();

        while (!isStopped) {
            isStopped = !menu();
        }

        clear();
        System.out.println("До новых встреч!");
    }

    private static void initPlayer() {
        System.out.printf("Введите никнейм для персонажа%n> ");

        String name = scr.nextLine().strip();

        if (name.length() < 2) {
            restart("Никнейм не может быть меньше двух символов", Main::initPlayer);
        } else {
            player = new Player(name);
        }
    }

    private static boolean menu() {
        clear();

        System.out.printf(
            "%s %s %s%n%nПозиция игрока: %s%nРадиус обнаружения: %.0f%n%n",
            coolSymbols,
            player.getNickname(),
            coolSymbols,
            player.getPosition().toString(),
            player.getDetectionRadius()
        );

        showTargets();

        System.out.printf(
            "%n1. Сканировать карту%n" +
            "2. Переместить игрока%n" +
            "3. Показать ближайшую цель%n" +
            "4. Добавить цель%n" +
            "5. Удалить цель%n" +
            "0. Выход" +
            "%n%nВыберите действие%n> "
        );

        int choice = getInt();

        switch (choice) {
            case 0 -> { return false; }
            case 1 -> scanMap();
            case 2 -> movePlayer();
            case 3 -> showNearestTarget();
            case 4 -> addTarget();
            case 5 -> removeTarget();
            default -> {
                pause("Такого пункта не существует");
                return true;
            }
        }

        pause("");
        return true;
    }

    public static void addTarget() {
        clear();

        System.out.printf("Придумайте название цели (от 3 символов)%n> ");
        String name = scr.nextLine().strip();

        if (name.length() < 3) {
            restart("Название цели должно состоять минимум из трех символов", Main::addTarget);
            return;
        }

        System.out.printf("Введите координату X цели%n> ");
        double x = getDouble();

        System.out.printf("Введите координату Y цели%n> ");
        double y = getDouble();

        player.addTarget(new Target(new Point(x, y), name));

        System.out.printf("%nВы успешно добавили цель %s!%n", name);
    }

    public static void removeTarget() {
        clear();

        if (player.getTargets().isEmpty()) {
            System.out.println("У вас нет целей");
            return;
        }

        System.out.println("Доступные цели");

        for (int i = 0; i < player.getTargets().size(); i++) {
            System.out.printf(
                "%d. %s%n",
                i + 1,
                player.getTargets().get(i).getName()
            );
        }

        System.out.printf(
            "%n0. Отмена%n%n" +
            "Выберите цель, которую хотите удалить%n" +
            "> "
        );

        int choice = getInt();

        if (choice < 0 || choice > player.getTargets().size()) {
            restart("Такого пункта не существует", Main::removeTarget);
            return;
        } else if (choice != 0) {
            Target deletedTarget = player.getTargets().get(--choice);

            player.removeTarget(choice);

            System.out.printf("%nВы успешно удалили цель %s%n", deletedTarget.getName());
        }
    }

    private static void showBanner() {
        clear();

        System.out.printf(
            "%s Добро пожаловать в Furry Radar %s%n%n",
            coolSymbols,
            coolSymbols
        );
    }

    private static void showTargets() {
        ArrayList<Target> targets = player.getTargets();

        if (targets.isEmpty()) {
            System.out.println("Целей нет");
            return;
        }

        System.out.println("Цели:");
        for (int i = 0; i < targets.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, targets.get(i).toString());
        }
    }

    private static void showNearestTarget() {
        clear();

        Target nearest = player.getNearestTarget();

        if (nearest == null) {
            System.out.println("На карте нет ни одной цели");
            return;
        }

        System.out.printf(
            "Ближайшая цель:%n%s%nРасстояние до нее: %.2f%n",
            nearest.toString(),
            player.getPosition().distanceTo(nearest.getPosition())
        );
    }

    private static void movePlayer() {
        clear();

        System.out.printf("Текущая позиция: %s%n%n", player.getPosition().toString());

        System.out.printf("Введите смещение по X%n> ");
        double dx = getDouble();

        System.out.printf("Введите смещение по Y%n> ");
        double dy = getDouble();

        player.move(dx, dy);

        System.out.printf("%nНовая позиция игрока: %s%n", player.getPosition().toString());
    }

    private static void scanMap() {
        clear();

        ArrayList<Target> detected = player.getDetectedTargets();

        if (detected.isEmpty()) {
            System.out.println("В зоне обнаружения нет целей");
            return;
        }

        System.out.printf("Обнаружено целей: %d%n%n", detected.size());

        for (int i = 0; i < detected.size(); i++) {
            Target target = detected.get(i);

            System.out.printf(
                "%d. %s (расстояние: %.2f)%n",
                i + 1,
                target.toString(),
                player.getPosition().distanceTo(target.getPosition())
            );
        }
    }
}
