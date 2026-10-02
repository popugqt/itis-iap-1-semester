import java.util.Scanner;

public class ClassWork {
    public static void main(String[] args) {
        TaskManager tasks = new TaskManager();

        if (args.length == 0) {
            System.out.println("Укажите номер задания: java ClassWork taskNumber");
            return;
        }

        int taskNumber = Integer.parseInt(args[0]);

        switch (taskNumber) {
            case 1:
                tasks.taskOne();
                return;

            case 2:
                tasks.taskTwo();
                return;

            case 3:
                tasks.taskThree();
                return;

            case 4:
                tasks.taskFour();
                return;

            case 5:
                tasks.taskFive();
                return;

            case 6:
                tasks.taskSix();
                return;

            case 7:
                tasks.taskSeven();
                return;

            case 8:
                tasks.taskEight();
                return;

            case 9:
                tasks.taskNine();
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

        for (int j=1; j<=m; j++) {
            for (int i=1; i<=n; i++) {
                System.out.print("*" + (i==n?"":" "));
            }

            System.out.println();
        }
    }

    public  void taskTwo() {
        int x = this.scr.nextInt();

        for (int j=1; j<=x; j++) {
            for (int i=1; i<=x; i++) {
                if (j == 1 && i == 1) {
                    System.out.print("  ");
                } else if (j == 1) {
                    System.out.print((i<10?" ":"") + i + " ");
                } else if (i == 1) {
                    System.out.print(j + " ");
                } else {
                    int res = j*i;

                    System.out.print((res<10?" "+res:res) + (i==x?"":" "));
                }
            }

            System.out.println();
        }
    }

    public void taskThree() {
        int n = this.scr.nextInt();
        long lastNumber = 1;
        long result = 0;

        for (int i=1; i<=n; i++) {
            lastNumber *= n;
            result += lastNumber;
        }

        System.out.println(result);
    }

    public void taskFour() {
        int n = this.scr.nextInt();
        long lastNumber = 1;
        long result = 0;

        for (int i=1; i<=n; i++) {
            lastNumber *= 2;
            result += lastNumber;
        }

        System.out.println(result);
    }

    public void taskFive() {
        int n = this.scr.nextInt();
        long result = 1;
        int i = 1;

        do {
            result *= i;
            i++;
        } while (i <= n);

        System.out.println(result);
    }

    public void taskSix() {
        int n = this.scr.nextInt();
        int x = this.scr.nextInt();
        long result = 1;
        int i = 1;

        do {
            result *= x;
            i++;
        } while (i <= n);

        System.out.println(result);
    }

    public void taskSeven() {
        int n = this.scr.nextInt();
        double x = this.scr.nextInt();
        double result = 0;

        for (int k=1; k<=n; k++) {
            int factorialResult = 1;
            double powerResult = 1;

            for (int i=1; i<=k; i++) {
                factorialResult *= i;
                powerResult *= x;
            }
            
            result += factorialResult * powerResult;
        }

        System.out.println(result);
    }

    public void taskEight() {

    }

    public void taskNine() {

    }
}