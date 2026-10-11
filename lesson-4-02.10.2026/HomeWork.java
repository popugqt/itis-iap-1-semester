import java.util.Scanner;

public class HomeWork {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Домашняя работа №4\nУкажите номер задания: java HomeWork taskNumber");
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

    // O(n)
    public void taskOne() {
        int n = this.scr.nextInt();
        long result = 1;

        for (int i=2; i<=n; i++) {
            result += i*i;
        }

        System.out.println(result);
    }

    // O(n^2)
    public void taskTwo() {
        int n = this.scr.nextInt();
        long result = 0;

        for (int i=1; i<=n; i++) {
            long localResult = i;
            
            for (int j=2; j<=(2*i-1); j++) {
                localResult *= i;
            }

            result += localResult;
        }

        System.out.println(result);
    }

    // O(n^2)
    public void taskThree() {
        int n = this.scr.nextInt();
        int result = 0;
        int localNumber = n;
        int currentNumber;
        int numberLength = 0;

        while (localNumber>0) {
            numberLength++;
            localNumber /= 10;
        }

        localNumber = n;

        while (localNumber>0) {
            currentNumber = localNumber%10;
            int currentResult = 1;

            localNumber /= 10;

            for(int i=0; i<numberLength; i++) {
                currentResult *= currentNumber;
            }

            result += currentResult;
        }

        System.out.println(n==result);
    }

    // O(n^2)
    public void taskFour() {
        int n = this.scr.nextInt();

        for (int i=1; i<=n; i++) {
            for (int j=1; j<=n; j++) {
                if (i >= j) {
                    System.out.print("*");
                }
            }

            System.out.println();
        }
    }

    // O(n^2)
    public void taskFive() {
        int n = this.scr.nextInt();

        for (int i=0; i<=n; i++) {
            for (int j=1; j<=2*n; j++) {
                if (j <= n-i+1) {
                    System.out.print(" ");
                } else if (j <= n+i) {
                    System.out.print("*");
                } else {
                    break;
                }
            }

            System.out.println();
        }
    }

    public void taskSix() {
        int n = this.scr.nextInt();
        String spaces = "";
        String str = "";

        for (int i=1; i<=n; i++) {
            str += "*";

            if (i<=n/2) {
                spaces += " ";
            }
        }

        for (int i=1; i<=n; i++) {
            if (i == (n/2 + 1)) {
                System.out.println(str);
            } else {
                System.out.println(spaces + "*");
            }
        }
    }

    public void taskSeven() {
        int n = this.scr.nextInt();

        for (int i=1; i<=n; i++) {
            String leftSpaces = "";
            String centerSpaces = "";
            int leftSpaceCount = 0;
            int centerSpaceCount = 0;

            if (i-1<n/2) {
                leftSpaceCount = i-1;
                centerSpaceCount = n-2*i;
            } else if (i-1==n/2) {
                leftSpaceCount = i-1;
            } else {
                leftSpaceCount = n-i;
                centerSpaceCount = n-2*leftSpaceCount-2;
            }

            for (int j=1; j<=leftSpaceCount; j++) {
                leftSpaces += " ";
            }

            for (int j=1; j<=centerSpaceCount; j++) {
                centerSpaces += " ";
            }

            System.out.println(leftSpaces + "*" + centerSpaces + (centerSpaceCount != 0 ? "*" : ""));
        }
    }

    public void taskEight() {
        int n = this.scr.nextInt();
        int fakeNumber;
        int spaceCount;
        int symblCount;

        for (int i=1; i<=n; i++) {
            String spaces = "";
            String str = "";

            fakeNumber = i<=n/2+1 ? i : n-i+1;
            spaceCount = n-2-fakeNumber;
            symblCount = 2*fakeNumber-1;

            for (int j=1; j<=n; j++) {
                if (j <= symblCount) {
                    str += "*";
                } if (j <= spaceCount) {
                    spaces += " ";
                }
            }

            System.out.println(spaces + str);
        }
    }

    public void taskNine() {
        int n = this.scr.nextInt();
        int spaceCount;
        int fakeNumber;
        String centerLine = "";

        for (int i=1; i<=(2*n-1); i++) {
            centerLine += "*";
        }

        for (int i=1; i<=2*n-1; i++) {
            if (i==n) {
                System.out.println(centerLine);
                continue;
            }

            fakeNumber = i<=n ? i : 2*n-i;
            spaceCount = 2*n-1-2*fakeNumber;

            String str = "";
            String spaces = "";
            for (int j=1; j<=2*n-1; j++) {
                if (j <= fakeNumber) {
                    str += "*";
                } if (j <= spaceCount) {
                    spaces += " ";
                }
            }

            System.out.println(str + spaces + str);
        }
    }
}
