import java.util.Scanner;

public class ClassWork {
    public static void main(String[] args) {
        TaskManager tasks = new TaskManager();

        if (args.length == 0 | args.length > 1) {
            System.out.println("Укажите номер задания: java ClassWork num");
            return;
        }

        int taskNumber = Integer.parseInt(args[0]);

        switch (taskNumber) {
            case 1:
                tasks.taskOne();
                return;
            default:
                System.out.println("Вы указали неверный номер задания");
                return;
        }
    }
}

class TaskManager {
    public Scanner scr = new Scanner(System.in);

    public void taskOne() {
        int m = this.scr.nextInt();
        int n = this.scr.nextInt();

        for (int j=0; j<m; i++) {
            for (int i=0; i<n; i++) {
                System.out.print("*" + (i==n-1?"":" "));
            }

            System.out.println();
        }
    }
}
