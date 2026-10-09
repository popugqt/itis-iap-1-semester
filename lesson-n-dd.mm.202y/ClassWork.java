import java.util.Scanner;

public class ClassWork {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Классная работа №...\nУкажите номер задания: java ClassWork taskNumber");
        }

        int taskNumber = Integer.parseInt(args[0]);
        TaskManager tasks = new TaskManager();

        switch (taskNumber) {
            case 1 -> tasks.taskOne();
            case 2 -> tasks.taskTwo();
            case 3 -> tasks.taskThree();
            case 4 -> tasks.taskFour();
            case 5 -> tasks.taskFive();
            case 6 -> tasks.taskSix();
            case 7 -> tasks.taskSeven();
            case 8 -> tasks.taskEight();
            case 9 -> tasks.taskNine();
            default -> System.out.println("Вы указали неверный номер задания");
        }
    }
}

class TaskManager {
    public Scanner scr = new Scanner(System.in);

    public void taskOne() {}

    public void taskTwo() { }

    public void taskThree() {}

    public void taskFour() {}

    public void taskFive() {}

    public void taskSix() {}

    public void taskSeven() {}

    public void taskEight() {}

    public void taskNine() {}
}