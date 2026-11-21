import java.util.Scanner;

public class ClassWork {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Классная работа №6\nУкажите номер задания: java ClassWork taskNumber");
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
            case 11 -> tasks.taskEleven();
            default -> System.out.println("Вы указали неверный номер задания");
        }
    }
}

class TaskManager {
    public Scanner scr = new Scanner(System.in);

    public int[] fillArray(int n) {
        int[] arr = new int[n];

        for (int i=0; i<n; i++) {
            arr[i] = scr.nextInt();
        }

        return arr;
    }

    public int[][] fillArray(int n, int m) {
        int[][] arr = new int[n][m];

        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {
                arr[i][j] = scr.nextInt();
            }
        }

        return arr;
    }

    public void printWithoutBorders(int[] arr) {
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + (i+1==arr.length?"":" "));
        }
    }

    public void printWithoutBorders(int[][] arr) {
        for (int i=0; i<arr.length; i++) {
            printWithoutBorders(arr[i]);
            if (i+1==arr.length) break;
            System.out.println();
        }
    }

    public boolean haveAChetDig(int x) {
        boolean flag = false;
        int currentNumber;

        while (x>0) {
            currentNumber = x%10;
            flag = currentNumber%2==0?true:false;
            x/=10;

            if (flag) break;
        }

        return flag;
    }

    public boolean isPalindrom(int x) {
        int ogNumber = x;
        int newNumber = 0;
        int currentNumber;

        while (x>0) {
            currentNumber = x%10;
            x/=10;
            newNumber = newNumber*10 + currentNumber;
        }

        return ogNumber==newNumber;
    }

    public int getSumDig(int x) {
        int result = 0;

        while (x>0) {
            result += x%10;
            x/=10;
        }

        return result;
    }

    public void taskOne() {
        int n = scr.nextInt();
        int[] arr = fillArray(n);
        int countChet = 0;
        int countNechet = 0;

        for (int i : arr) {
            if (i%2==0) {
                countChet++;
            } else {
                countNechet++;
            }
        }

        System.out.println("Четных: " + countChet);
        System.out.println("Нечетных: " + countNechet);
    }

    public void taskTwo() {
        int n = scr.nextInt();
        int[] arr = fillArray(n);
        boolean flag = true;

        for (int i=0; i<n; i++) {
            if (i==0) {
                continue;
            } else {
                flag = arr[i-1] <= arr[i];

                if (!flag) {
                    break;
                }
            }
        }

        System.out.println(flag);
    }

    public void taskThree() {
        int n = scr.nextInt();
        int[] arr1 = fillArray(n);
        int[] arr2 = fillArray(n);
        int[] newArr = new int[2*n];
        int newArrIndex = -1;

        for (int i=0; i<n; i++) {
            newArr[++newArrIndex] = arr1[i];
            newArr[++newArrIndex] = arr2[i];
        }

        printWithoutBorders(newArr);
        System.out.println();
    }

    public void taskFour() {
        int n = scr.nextInt();
        int[] arr = fillArray(n);
        boolean flag = true;

        for (int i : arr) {
            if (i>=0) {
                flag = haveAChetDig(i);
            } if (!flag) {
                break;
            }
        }

        System.out.println(flag);
    }

    public void taskFive() {
        int n = scr.nextInt();
        int[][] arr = new int[n][n];

        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                arr[i][j] = j%2==(i%2==1?1:0)?1:0;
            }
        }

        printWithoutBorders(arr);
        System.out.println();
    }

    public void taskSix() {
        int n = scr.nextInt();
        int[][] arr = fillArray(n, n);
        int currentItem;

        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                currentItem = arr[i][j];

                if (i==j) {
                    currentItem = 1;
                } if (i==n-j-1) {
                    currentItem = 2;
                }

                arr[i][j] = currentItem;
            }
        }

        printWithoutBorders(arr);
    }

    public void taskSeven() {
        int m = scr.nextInt();
        int n = scr.nextInt();
        boolean flag = false;
        int[][] arr = fillArray(m, n);
        int[] resultArr = new int[m];
        int resultColumn = 0;

        for (int j=0; j<m; j++) {
            flag = true;
            resultColumn = j+1;

            for (int i=0; i<n; i++) {
                resultArr[i] = arr[i][j];

                if (arr[i][j]%3!=0) {
                    flag = false;
                    break;
                }
            }

            if (flag) break;
        }

        System.out.println("Результат: " + flag);
        System.out.print("Потому что " + resultColumn + " столбец содержит: ");
        printWithoutBorders(resultArr);
        System.out.println();
    }

    public void taskEight() {
        int m = scr.nextInt();
        int n = scr.nextInt();
        int[][] arr = fillArray(m, n);
        int countNumbers = 0;
        int countNumbersLine;

        for (int i=0; i<m; i++) {
            countNumbersLine = 0;

            for (int j=0; j<n; j++) {
                countNumbersLine += getSumDig(arr[i][j])==10?1:0;
            }

            countNumbers += countNumbersLine==1?1:0;
        }

        System.out.println("Результат: " + (countNumbers==m));
    }

    public void taskNine() {
        int n = scr.nextInt();
        int[][] arr = fillArray(n, n);
        int result = 0;

        for (int i=0; i<n; i++) {
            if (i==0 | i==n-1) {
                for (int j=0; j<n; j++) {
                    result += arr[i][j];
                }
            } else {
                result += arr[i][0] + arr[i][n-1];
            }
        }        

        System.out.print("Результат: " + result);
        System.out.println();
    }

    public void taskTen() {
        int n = scr.nextInt();
        int[][] arr = new int[n][n];
        int fakeI;
        int left;
        int center;

        for (int i=0; i<n; i++) {
            fakeI = i<=n/2?i+1:n-i;
            center = fakeI*2-1;
            left = (n-center)/2-1;

            for (int j=0; j<n; j++) {
                if (j<=left) {
                    arr[i][j] = 0;
                } else if (j <= left+center) {
                    arr[i][j] = 1;
                } else {
                    arr[i][j] = 0;
                }
            }
        }

        printWithoutBorders(arr);
    }

    public void taskEleven() {
        int m = scr.nextInt();
        int n = scr.nextInt();
        int[][] arr = fillArray(n, m);
        boolean isCorrect = true;
        int count;

        for (int i=0; i<m; i++) {
            count = 0;

            for (int j=0; j<n; j++) {
                if (isPalindrom(arr[i][j])) {
                    count++;
                } if (count>1) break;
            }

            if (count!=1) {
                isCorrect = false;
                break;
            }
        }

        System.out.println(isCorrect);
    }
}