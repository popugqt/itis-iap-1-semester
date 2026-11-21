import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private static Scanner scr = new Scanner(System.in);
    private static ArrayList<Pet> pets = new ArrayList<>();
    private static int petIndex = -1;
    private static Pet currentPet;
    private static String clearScreenSymbols = "\n".repeat(32);
    private static String coolSymbols = "*".repeat(10);


    // Util
    private static void restart(String message, Runnable action) {
        System.out.printf("%s%n%nНажмите на клавишу Enter для продолжения...", message);
        scr.nextLine();
        action.run();
    }

    private static void clear() {
        System.out.print(clearScreenSymbols);
    }

    private static int getInt() {
        return Integer.parseInt(scr.nextLine());
    }

    // Main
    public static void main(String[] args) {
        boolean isStopped = false;

        while (!isStopped) {
            choicePet();
    
            if (petIndex == -1) {
                clear();
                isStopped = true;
            } else {
                isStopped = !petMenu();
            }
        }

        System.out.println("До новых встреч!");
    }

    // Menu
    private static void choicePet() {
        int i = 0;

        clear();
        showBanner();

        if (!pets.isEmpty()) {
            System.out.printf("Выбирите питомца для взаимодействия%n");

            for (; i<pets.size(); i++) {
                System.out.printf(
                    "%d. %s%n", 
                    i+1, 
                    pets.get(i).getName()
                );
            }

            System.out.printf("%n");
        }

        System.out.printf("Доступные действия%n");
        System.out.printf("%d. Добавить нового питомца%n", ++i);
        
        if (!pets.isEmpty()) {
            System.out.printf("%d. Отпустить питомца%n", ++i);
        }
        
        System.out.printf("0. Выйти%n%n> ");

        int choice = getInt();

        if (choice < 0 || choice > i) {
            restart("Такого пункта не существует", Main::choicePet);
            return;
        }

        if (choice == 0) {
            petIndex = -1;
        } else if ((choice == i && i == 1) || (choice == i-1)) {
            addPet();
            restart("Возвращаю в меню выбора питомца", Main::choicePet);
            return;
        } else if (choice == i) {
            removePet();
            restart("Возвращаю в меню выбора питомца", Main::choicePet);
            return;
        } else {
            petIndex = --choice;
        }
    }

    private static boolean petMenu() {
        if (petIndex == -1) {
            return false;
        }
        
        currentPet = pets.get(petIndex);
        
        System.out.printf(
            "%s%s %s %s%n%n"+
            "1. Показать состояние%n"+
            "2. Поиграть%n"+
            "3. Отдохнуть%n"+
            "4. Дать вкусняшку%n"+
            "0. Назад"+
            "%n%nВыбирите действие%n> ",
            clearScreenSymbols,
            coolSymbols,
            currentPet.getName(),
            coolSymbols
        );

        int choice = getInt();

        switch (choice) {
            case 0 -> {return true;}
            case 1 -> restart(currentPet.getStatus(), Main::petMenu);
            case 2 -> restart(currentPet.play(), Main::petMenu);
            case 3 -> restart(currentPet.rest(), Main::petMenu);
            case 4 -> restart(currentPet.giveTreat(), Main::petMenu);
            default -> restart("Такого пункта не существует", Main::petMenu);
        }

        return true;
    }

    public static void addPet() {
        clear();

        System.out.printf("Придумайте имя для питомца (от 3 символов)%n> ");
        String name = scr.nextLine();

        if (name.length() < 3) {
            restart("%nИмя питомца должно состоять минимум из трех символов", Main::addPet);
            return;
        }

        pets.add(new Pet(name));

        System.out.printf("%nВы успешно добавили питомца %s!%n%n", name);
    }

    public static void removePet() {
        clear();
        
        if (pets.isEmpty()) {
            System.out.println("Вы не владеете питомцами!");
            return;
        }

        System.out.println("Доступные питомцы");

        for (int i=0; i<pets.size(); i++) {
            System.out.printf(
                "%d. %s%n", 
                i+1, 
                pets.get(i).getName()
            );
        }

        System.out.printf(
            "%n0. Отмена%n%n"+
            "Выбирите питомца, которого хотите отпустить%n"+
            "> "
        );
        
        int choice = getInt();

        if (choice < 0 || choice > pets.size()) {
            restart("Такого пункта не существует", Main::removePet);
            return;
        } else if (choice != 0) {
            Pet deletedPet = pets.get(--choice);
            
            pets.remove(choice);

            System.out.printf("%nВы успешно отпустили питомца %s%n%n", deletedPet.getName());
        }
    }

    // Text
    private static void showBanner() {
        System.out.printf(
            "%s%s Добро пожаловать в Твой виртуальный питомец %s%n%n",
            clearScreenSymbols,
            coolSymbols,
            coolSymbols
        );
    }
}