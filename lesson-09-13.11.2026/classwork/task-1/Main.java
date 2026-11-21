import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private static ArrayList<CryptoWallet> wallets = new ArrayList<>();
    private static CryptoWallet wallet;
    private static Scanner scr = new Scanner(System.in);

    public static void main(String[] args) {
        boolean isStopped = false;

        while (!isStopped) {
            wallet = choiceWallet();
    
            if (wallet == null) {
                clear("До новых встреч!");
                isStopped = true;
            } else {
                isStopped = !walletMenu();
            }
        }
    }

    public static CryptoWallet choiceWallet() {
        while (true) {
            clear();
            System.out.println("********** Выбор кошелька **********\n");

            if (wallets.isEmpty()) {
                System.out.println("Кошельков пока нет.\n");
            } else {
                for (int i = 0; i < wallets.size(); i++) {
                    CryptoWallet w = wallets.get(i);
                    System.out.printf(
                        "%d. %s (USD: %.2f, BTC: %.6f)%n",
                        i + 1,
                        w.getOwner(),
                        w.getUsdBalance(),
                        w.getBtcBalance()
                    );
                }

                System.out.println();
            }

            System.out.printf("%d. Создать новый кошелек%n", wallets.size() + 1);
            System.out.println("0. Выход");
            System.out.print("\nВыберите действие: ");

            int choice = getInt();

            if (choice == 0) {
                return null;
            }

            if (choice == wallets.size() + 1) {
                return createWallet();
            }

            if (choice >= 1 && choice <= wallets.size()) {
                return wallets.get(choice - 1);
            }

            restart("Неизвестная команда", () -> {});
        }
    }

    public static boolean walletMenu() {
        while (true) {
            clear();
            System.out.println("********** Криптокошелек **********\n");
            System.out.println("Владелец: " + wallet.getOwner());
            System.out.printf(
                "Курс BTC: %.2f USD, комиссия: %.0f%%%n%n",
                CryptoWallet.getBtcPrice(),
                CryptoWallet.getCommission()
            );

            System.out.println("1. Показать баланс");
            System.out.println("2. Купить BTC");
            System.out.println("3. Продать BTC");
            System.out.println("4. Перевести BTC");
            System.out.println("0. Сменить кошелек");
            System.out.print("\nВыберите действие: ");

            switch (getInt()) {
                case 1:
                    restart(wallet.showBalance(), () -> {});
                    break;
                case 2:
                    buyBtc();
                    break;
                case 3:
                    sellBtc();
                    break;
                case 4:
                    transferBtc();
                    break;
                case 0:
                    return true;
                default:
                    restart("Неизвестная команда", () -> {});
            }
        }
    }

    private static CryptoWallet createWallet() {
        clear();
        System.out.print("Введите имя владельца: ");
        String owner = scr.nextLine();

        System.out.print("Введите начальный баланс (USD): ");
        double balance = getDouble();

        CryptoWallet newWallet = new CryptoWallet(owner, balance);
        wallets.add(newWallet);

        return newWallet;
    }

    private static void buyBtc() {
        System.out.print("\nСколько BTC купить: ");
        double amount = getDouble();

        double cost = amount * CryptoWallet.getBtcPrice();
        cost *= 1 + CryptoWallet.getCommission() / 100;

        String message = wallet.buyBtc(amount)
            ? String.format("Куплено %.6f BTC за %.2f USD", amount, cost)
            : "Не удалось купить BTC: недостаточно средств или неверная сумма";

        restart(message, () -> {});
    }

    private static void sellBtc() {
        System.out.print("\nСколько BTC продать: ");
        double amount = getDouble();

        double revenue = amount * CryptoWallet.getBtcPrice();
        revenue *= 1 - CryptoWallet.getCommission() / 100;

        String message = wallet.sellBtc(amount)
            ? String.format("Продано %.6f BTC за %.2f USD", amount, revenue)
            : "Не удалось продать BTC: недостаточно BTC или неверная сумма";

        restart(message, () -> {});
    }

    private static void transferBtc() {
        ArrayList<CryptoWallet> others = new ArrayList<>();

        for (CryptoWallet w : wallets) {
            if (w != wallet) {
                others.add(w);
            }
        }

        if (others.isEmpty()) {
            restart("Нет других кошельков для перевода", () -> {});
            return;
        }

        System.out.println("\nКому перевести:");

        for (int i = 0; i < others.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, others.get(i).getOwner());
        }

        System.out.print("Выберите получателя: ");
        int choice = getInt();

        if (choice < 1 || choice > others.size()) {
            restart("Неизвестная команда", () -> {});
            return;
        }

        CryptoWallet receiver = others.get(choice - 1);

        System.out.print("Сколько BTC перевести: ");
        double amount = getDouble();

        String message = wallet.transferBtc(receiver, amount)
            ? String.format("Переведено %.6f BTC пользователю %s", amount, receiver.getOwner())
            : "Не удалось перевести BTC: недостаточно BTC или неверная сумма";

        restart(message, () -> {});
    }

    public static void clear() {
        System.out.println("\n".repeat(31));
    }

    public static void clear(String message) {
        clear();

        System.out.println(message);
    }

    public static int getInt() {
        try {
            return Integer.parseInt(scr.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static double getDouble() {
        try {
            return Double.parseDouble(scr.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void restart(String message, Runnable action) {
        System.out.printf(
            "%s%n%nДля продолжения нажмите на клавишу Enter...",
            message
        );

        scr.nextLine();
        action.run();
    }
}
