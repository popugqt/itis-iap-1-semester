import java.util.Scanner;

public class HomeWork {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите номер задания: java HomeWork taskNumber");
        }

        int taskNumber = Integer.parseInt(args[0]);
        TaskManager tasks = new TaskManager();

        switch (taskNumber) {
            case 1:
                tasks.taskOne();
                break;

            
        }
    }
}

class TaskManager {
    public static Scanner scr = new Scanner(System.in);
}
