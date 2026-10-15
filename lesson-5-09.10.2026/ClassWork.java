import java.util.Scanner;
import java.util.Arrays;

public class ClassWork {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Классная работа №5\nУкажите номер задания: java ClassWork taskNumber");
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

    public int getMaxValue(int[] arr) {
        int maxNumber;

        if (arr.length == 0) {
            return 0;
        }

        maxNumber = arr[0];
        for (int i=1; i<arr.length; i++) {
            if (arr[i] > maxNumber) {
                maxNumber = arr[i];
            }
        }

        return maxNumber;
    }

    public int[] getMaxValueWithIndx(int[] arr) {
        int maxNumber;
        int maxNumberIndx = 0;

        if (arr.length == 0) {
            return new int[]{0, 0};
        }

        maxNumber = arr[0];
        for (int i=1; i<arr.length; i++) {
            if (arr[i] > maxNumber) {
                maxNumber = arr[i];
                maxNumberIndx = i;
            }
        }

        return new int[]{maxNumber, maxNumberIndx};
    }

    public int[] fillArray(int n) {
        int[] arr = new int[n];

        for (int i=0; i<n; i++) {
            arr[i] = scr.nextInt();
        }

        return arr;
    }

    public int[][] fillArray(int m, int n) {
        int[][] arr = new int[m][n];

        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                arr[i][j] = scr.nextInt();
            }
        }

        return arr;
    }

    public int[] copyArray(int[] arr) {
        int[] newArr = new int[arr.length];
        
        for (int i=0; i<arr.length; i++) {
            newArr[i] = arr[i];
        }

        return newArr;
    }

    public void printArrayWithoutBorders (int[] arr) {
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + (i+1==arr.length?"":" "));
        }
    }

    public void printArrayWithoutBorders (int[][] arr) {
        for (int i=0; i<arr.length; i++) {
            for (int j=0; j<arr[i].length; j++) {
                System.out.print(arr[i][j] + (j+1==arr[i].length?"":" "));
            }

            System.out.println();
        }
    }

    public void taskOne() {
        int n = scr.nextInt();
        int arr[] = fillArray(n);

        int[] maxNumberWithIndx = getMaxValueWithIndx(arr);

        System.out.println("Максимум: " + maxNumberWithIndx[0]);
        System.out.println("Индекс: " + maxNumberWithIndx[1]);
    }

    public void taskTwo() {
        int n = scr.nextInt();
        int arr[] = fillArray(n);
        int negativeCount = 0;

        for (int number : arr) {
            if (number<0) {
                negativeCount++;
            }

            if (negativeCount >= 2) {
                System.out.println(true);
                break;
            }
        }

        System.out.println(false);
    }

    public void taskThree() {
        int n = this.scr.nextInt();
        int arr1[] = fillArray(n);
        int arr2[] = fillArray(n);
        int countEquals = 0;

        for (int i=0; i<n; i++) {
            if (arr1[i]==arr2[i]) {
                countEquals++;
            }
        }

        System.out.println(countEquals==n?true:false);
    }

    public void taskFour() {
        int n = scr.nextInt();
        int[] arr = fillArray(n);
        int[] newArr = copyArray(arr);

        for (int i=0; i<n; i++) {
            newArr[i] = newArr[i]>0?newArr[i]:0;
        }

        printArrayWithoutBorders(newArr);
    }

    public void taskFive() {
        int n = scr.nextInt();
        int[] arr = fillArray(n);
        int lastValue = arr[n-1];

        for (int i=n-1; i>=0; i--) {
            arr[i] = i!=0?arr[i-1]:lastValue;
        }

        printArrayWithoutBorders(arr);
    }

    public void taskSix() {
        int m = scr.nextInt();
        int n = scr.nextInt();
        int[][] arr = fillArray(m, n);
        int[] sumRows = new int[m];
        int[] sumColumns = new int[n];

        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                sumRows[i] += arr[i][j];
            }
        }

        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {
                sumColumns[i] += arr[j][i];
            }
        }

        System.out.print("Суммы строк: ");
        printArrayWithoutBorders(sumRows);

        System.out.print("\nСуммы столбцов: ");
        printArrayWithoutBorders(sumColumns);

        System.out.println();
    }

    public void taskSeven() {
        int m = scr.nextInt();
        int n = scr.nextInt();
        int[][] arr = fillArray(m, n);
        int[] maxRows = new int[m];
        int[] maxColumns = new int[n];

        for (int i=0; i<m; i++) {
            maxRows[i] = getMaxValue(arr[i]);
        }

        for (int i=0; i<m; i++) {
            maxColumns[i] = arr[0][i];

            for (int j=0; j<n; j++) {
                maxColumns[i] = maxColumns[i]<arr[j][i]?arr[j][i]:maxColumns[i];
            }
        }

        System.out.print("Максимумы строк: ");
        printArrayWithoutBorders(maxRows);

        System.out.print("\nМаксимумы столбцов: ");
        printArrayWithoutBorders(maxColumns);

        System.out.println();
    }

    public void taskEight() {
        int n = scr.nextInt();
        int[][] arr = fillArray(n, n);
        boolean isDiag = true;

        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                if (i!=j && arr[i][j] != 0) {
                    isDiag = false;
                }

                if (!isDiag) {
                    break;
                }
            }

            if (!isDiag) {
                break;
            }
        }

        System.out.println(isDiag);
    }

    public void taskNine() {
        int m = scr.nextInt();
        int n = scr.nextInt();
        int[][] oldArr = fillArray(m, n);
        int[][] newArr = new int[n][m];

        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                newArr[j][i] = oldArr[i][j];
            }
        }

        printArrayWithoutBorders(newArr);
    }
}