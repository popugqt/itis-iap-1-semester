import java.util.Scanner;

public class Main {
    private static Scanner scr = new Scanner(System.in);
    private static String border = "=".repeat(10);

    private enum Color {
        RESET("\033[0m"),
        INPUT("\033[33m"),
        ACCOUNT("\033[36m");

        private final String code;

        Color(String code) {
            this.code = code;
        }

        public String getCode() {
            return code;
        }
    }

    public static void print(String message) {
        System.out.print(Color.RESET.getCode());
        System.out.println(message);
    }

    private static void clear() {
        print("\f".repeat(20));
    }

    private static String readLine(String prompt) {
        System.out.print(String.format(
            "%s%n%s%n\t> %s",
            Color.RESET.getCode(),
            prompt,
            Color.INPUT.getCode()
        ));

        String result = scr.nextLine().trim();
        System.out.print(Color.RESET.getCode());
        
        return result;
    }

    private static int readInt(String prompt) {
        try {
            return Integer.parseInt(readLine(prompt));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String accountLabel(Account current) {
        if (current == null) {
            return "не выполнен вход";
        }

        return Color.ACCOUNT.getCode() + current.getLogin() + Color.RESET.getCode();
    }

    public static void main(String[] args) {
        AccountRegistry registry = new AccountRegistry();
        Account current = null;

        while (true) {
            clear();
            print(String.format("%s МЕНЮ %s", border, border));
            print(String.format("Аккаунт: %s", accountLabel(current)));
            print("");
            print("1. Регистрация");
            print("2. Вход");
            print("3. Открыть уроки");
            print("4. Промокод");
            print("5. Аккаунты и выручка");

            if (current != null) {
                print("6. Выйти");
            }

            print("0. Завершить");

            String choice = readLine("Выберите пункт меню");

            switch (choice) {
                case "1": {
                    String login = readLine("Введите логин");
                    String code = readLine("Введите тестовый код");
                    String tariff = readLine("Введите тариф (FREE/PREMIUM)");

                    boolean premium;
                    if (tariff.equals("FREE")) {
                        premium = false;
                    } else if (tariff.equals("PREMIUM")) {
                        premium = true;
                    } else {
                        print("Неизвестный тариф, регистрация отклонена");
                        break;
                    }

                    if (registry.register(login, code, premium)) {
                        print("Регистрация успешна");
                    } else {
                        print("Регистрация отклонена");
                    }
                    break;
                }
                case "2": {
                    String login = readLine("Введите логин");
                    String code = readLine("Введите тестовый код");

                    Account acc = registry.findByLogin(login);
                    if (acc != null && acc.authenticate(code)) {
                        current = acc;
                        print("Вход выполнен");
                    } else {
                        current = null;
                        print("Вход отклонен");
                    }
                    break;
                }
                case "3": {
                    if (current == null) {
                        print("Сначала войдите в аккаунт");
                        break;
                    }

                    int count = readInt("Введите количество уроков");
                    if (current.useLesson(count)) {
                        print("Уроки открыты");
                    } else {
                        print("Не удалось открыть уроки");
                    }
                    break;
                }
                case "4": {
                    if (current == null) {
                        print("Сначала войдите в аккаунт");
                        break;
                    }

                    if (!(current instanceof PromoApplicable)) {
                        print("Промокод недоступен для этого аккаунта");
                        break;
                    }

                    PromoApplicable promo = (PromoApplicable) current;
                    String promoCode = readLine("Введите промокод");

                    if (promo.applyPromo(promoCode)) {
                        print("Промокод применен");
                    } else {
                        print("Промокод отклонен");
                    }
                    break;
                }
                case "5": {
                    if (registry.getCount() == 0) {
                        print("Аккаунтов нет");
                        break;
                    }

                    for (int i=0; i<registry.getCount(); i++) {
                        print(String.format("%d. %s", i+1, registry.getAccount(i)));
                        print("");
                    }

                    print(String.format("Общая выручка: %d", registry.calculateMonthlyRevenue()));
                    break;
                }
                case "6": {
                    if (current == null) {
                        print("Неизвестная команда");
                        break;
                    }

                    current = null;
                    print("Вы вышли");
                    break;
                }
                case "0": {
                    return;
                }
                default:
                    print("Неизвестная команда");
            }

            readLine("Нажмите Enter для продолжения");
        }
    }
}