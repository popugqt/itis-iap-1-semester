import java.util.Scanner;

public class Main {
    private static Scanner scr = new Scanner(System.in);
    private static String border = "=".repeat(10);

    public static void print(String message) {
        System.out.print(Color.RESET);
        System.out.println(message);
    }

    private static void success(String message) {
        print(Color.paint(Color.SUCCESS, message));
    }

    private static void error(String message) {
        print(Color.paint(Color.ERROR, message));
    }

    private static void info(String message) {
        print(Color.paint(Color.LABEL, message));
    }

    private static void clear() {
        print("\f".repeat(20));
    }

    private static String readLine(String prompt) {
        System.out.print(Color.RESET);
        System.out.print(String.format("%n%s%n\t> %s", prompt, Color.INPUT));
        return scr.nextLine().trim();
    }

    private static int readInt(String prompt) {
        try {
            return Integer.parseInt(readLine(prompt));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void main(String[] args) {
        Company company = new Company();

        while (true) {
            clear();
            print(String.format("%s%s МЕНЮ %s%s",
                Color.TITLE, border, border, Color.RESET));
            print(String.format("%sСотрудников:%s %s",
                Color.LABEL, Color.RESET, Color.paint(Color.ACCENT, company.getCount())));
            print("");
            print("1. Добавить сотрудника");
            print("2. Начислить");
            print("3. Изменить статус");
            print("4. Список");
            print("5. Отчет");
            print("0. Выход");

            String choice = readLine("Выберите пункт меню");

            switch (choice) {
                case "1": {
                    String id = readLine("Введите табельный номер (EMP-0001)");
                    String name = readLine("Введите имя");
                    String type = readLine("Введите тип (FULL/HOURLY)");

                    boolean fullTime;
                    if (type.equals("FULL")) {
                        fullTime = true;
                    } else if (type.equals("HOURLY")) {
                        fullTime = false;
                    } else {
                        error("Неизвестный тип");
                        break;
                    }

                    int pay = readInt(fullTime ? "Введите оклад" : "Введите ставку за час");

                    if (company.hire(id, name, pay, fullTime)) {
                        success("Сотрудник добавлен");
                    } else {
                        error("Не удалось добавить сотрудника");
                    }
                    break;
                }
                case "2": {
                    String id = readLine("Введите табельный номер");

                    Employee emp = company.findById(id);
                    if (emp == null) {
                        error("Сотрудник не найден");
                        break;
                    }

                    if (emp instanceof BonusEligible) {
                        BonusEligible be = (BonusEligible) emp;
                        int amount = readInt("Введите сумму премии");

                        if (be.addBonus(amount)) {
                            success("Премия начислена");
                        } else {
                            error("Премия отклонена");
                        }
                    } else if (emp instanceof HourlyEmployee) {
                        HourlyEmployee he = (HourlyEmployee) emp;
                        int hours = readInt("Введите количество часов");

                        if (he.addHours(hours)) {
                            success("Часы учтены");
                        } else {
                            error("Часы отклонены");
                        }
                    } else {
                        error("Сотруднику нельзя начислить премию или часы");
                    }
                    break;
                }
                case "3": {
                    String id = readLine("Введите табельный номер");

                    Employee emp = company.findById(id);
                    if (emp == null) {
                        error("Сотрудник не найден");
                        break;
                    }

                    EmployeeStatus[] values = EmployeeStatus.values();
                    StringBuilder sb = new StringBuilder("Доступные статусы: ");

                    for (int i=0; i<values.length; i++) {
                        sb.append(String.format(
                            "%s%s",
                            values[i].name(),
                            (values.length-i-1==0?"":" ")
                        ));
                    }

                    info(sb.toString());

                    String input = readLine("Введите статус");
                    EmployeeStatus next = null;

                    for (int i=0; i<values.length; i++) {
                        if (values[i].name().equalsIgnoreCase(input)) {
                            next = values[i];
                            break;
                        }
                    }

                    if (next == null) {
                        error("Неизвестный статус");
                        break;
                    }

                    if (emp.changeStatus(next)) {
                        success(String.format("Статус изменен на %s", next.getLabel()));
                    } else {
                        error("Переход отклонен");
                    }
                    break;
                }
                case "4": {
                    if (company.getCount() == 0) {
                        info("Сотрудников нет");
                        break;
                    }

                    for (int i=0; i<company.getCount(); i++) {
                        print(String.format("%d. %s", i+1, company.getEmployee(i)));
                        print("");
                    }
                    break;
                }
                case "5": {
                    print(String.format("%sФонд выплат:%s %s",
                        Color.LABEL, Color.RESET,
                        Color.paint(Color.VALUE, company.calculatePayroll())));

                    Employee best = company.findHighestPaid();
                    if (best == null) {
                        error("Нет работающих сотрудников");
                    } else {
                        print(String.format(
                            "%sМаксимальная выплата:%s %s (таб. %s, %s)",
                            Color.LABEL, Color.RESET,
                            Color.paint(Color.ACCENT, best.getName()),
                            Color.paint(Color.VALUE, best.getId()),
                            Color.paint(Color.VALUE, best.calculateSalary())
                        ));
                    }
                    break;
                }
                case "0": {
                    return;
                }
                default:
                    error("Неизвестная команда");
            }

            readLine("Нажмите Enter для продолжения");
        }
    }
}