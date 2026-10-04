import java.util.Currency;
import java.util.Scanner;

public class HomeWork {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Домашняя работа №3\nУкажите номер задания: java HomeWork taskNumber");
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
            case 10 -> tasks.taskTen();
            default -> System.out.println("Вы указали неверный номер задания");
        }
    }
}

class TaskManager {
    public Scanner scr = new Scanner(System.in);

    public void taskOne() {
        int n = this.scr.nextInt();

        for (int i=1; i<n; i++) {
            System.out.print(n%i==0 ? i + " " : "");
        }

        System.out.println(n);
    }

    public void taskTwo() {
        int n = this.scr.nextInt();
        int countNumber = 0;
        int currentNumber;

        while (n>0) {
            currentNumber = n%10;
            n /= 10;
            countNumber += currentNumber%2==0 ? 1 : 0;
        }

        System.out.println(countNumber);
    }

    public void taskThree() {
        int n = this.scr.nextInt();
        int maxNumber = 0;
        int currentNumber;

        while (n>0) {
            currentNumber = n%10;
            n /= 10;
            maxNumber = maxNumber>currentNumber ? maxNumber : currentNumber;
        }

        System.out.println(maxNumber);
    }

    public void taskFour() {
        int a = this.scr.nextInt();
        int n = this.scr.nextInt();
        long resutl = 1;

        for (int i=1; i<=n; i++) {
            resutl *= a;
        }

        System.out.println(resutl);
    }

    public void taskFive() {
        int n = this.scr.nextInt();
        int k = this.scr.nextShort();
        int count = 0;
        int currentNumber;

        while (n>0) {
            currentNumber = n%10;
            n /= 10;

            count += currentNumber==k ? 1 : 0;
        }

        System.out.println(count);
    }

    public void taskSix() {
        int n = this.scr.nextInt();
        long resutl = 1;

        for (int i=1; i<=n; i++) {
            resutl *= i%2==1 ? i : 1;
        }

        System.out.println(resutl);
    }

    public void taskSeven() {
        int pozitiveCount = 0;
        int negativeCount = 0;
        short n;

        while (true) {
            n = this.scr.nextShort();

            if (n>0) {
                pozitiveCount++;
            } else if (n<0) {
                negativeCount++;
            } else {
                break;
            }
        }

        System.out.printf("Положительных: %d\nОтрицательных: %d\n", pozitiveCount, negativeCount);
    }

    public void taskEight() {
        int maxNumber = 0;
        int n;

        while (true) {
            n = this.scr.nextInt();

            if (maxNumber<n) {
                maxNumber = n;
            } else if (n==0) {
                break;
            }
        }

        System.out.println(maxNumber);
    }

    public void taskNine() {
        int n = this.scr.nextInt();
        int countPoslOne = 0;
        int countPoslTwo = 0;
        int lengthNumber = 0;
        int lastNumber = -1;
        int currentNumber;

        while (n>0) {
            currentNumber = n%10;
            n /= 10;
            lengthNumber += 1;

            if (lastNumber == -1) {
                countPoslOne++;
            } else if (lastNumber >= currentNumber) {
                countPoslOne++;
            } else if (lastNumber < currentNumber) {
                countPoslTwo++;
            }
            
            lastNumber = currentNumber;
        }
        System.out.println((countPoslOne+countPoslTwo)==lengthNumber && countPoslOne != lengthNumber && countPoslTwo != lengthNumber);
    }

    public void taskTen() {
        int n = this.scr.nextInt();
        String result = "";

        while (n>0) {
            result = n%2 + result;

            n /= 2;
        }

        System.out.println("0b"+result);
    }
}
