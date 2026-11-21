import java.util.Scanner;

public class HomeWork {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Домашняя работа №6\nУкажите номер задания: java HomeWork taskNumber");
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

    public int[][] fillArray (int n, int m) {
        int[][] arr = new int[n][m];
        for (int i=0; i<n; i++) {
            arr[i] = fillArray(m);
        }

        return  arr;
    }

    public void print(Object message) {
        System.out.print(message);
    }

    public void print(int[] arr, String... sep) {
        for (int i=0; i<arr.length; i++) {
            print(arr[i] + (i+1==arr.length?"":(sep==null?"":sep[0])+" "));
        }
    }

    public void print(int[][] arr, String... sep) {
        for (int i=0; i<arr.length; i++) {
            if (sep==null) {
                print(arr[i]);
            } else {
                print(arr[i], sep[0]);
            }

            println("");
        }
    }

    public void println(Object message) {
        System.out.println(message);
    }

    public void taskOne() {
        int n = scr.nextInt();
        int[] arr = fillArray(n);
        int currentStart = -1;
        int maxStart = 0;
        int currentLength = 0;
        int maxLength = 0;

        for (int i=1; i<=n; i++) {
            if (i==n) {
                if (currentLength!=0) {
                    currentLength++;

                    if (maxLength < currentLength) {
                        maxLength = currentLength;
                        maxStart = currentStart;
                        currentStart = -1;
                    }
                }
            } else if (arr[i-1]<arr[i]) {
                if (currentStart==-1) {
                    currentStart = i-1;
                    currentLength = 0;
                }

                currentLength++;
            } else {
                if (currentLength > maxLength) {
                    maxLength = currentLength;
                    maxStart = currentStart;
                    currentStart = -1;
                }
            }
        }

        System.out.println("Индекс: " + maxStart);
        System.out.println("Длина: " + maxLength+1);
    }

    public void taskTwo() {
        int n = scr.nextInt();
        int[] arr = fillArray(n);
        int max = Integer.MIN_VALUE;
        int twoMax = Integer.MIN_VALUE;

        for (int i : arr) {
            if (i > max) {
                twoMax = max;
                max = i;
            } else if (i > twoMax & i!=max) {
                twoMax = i;
            }
        }

        println(twoMax==Integer.MIN_VALUE?"NO":twoMax);
    }

    public void taskThree() {
        int n = scr.nextInt();
        int[] arr = fillArray(n);
        int[] newArr = new int[n];
        int ind = 0;

        for (int i : arr) {
            if (i%2==0) {
                newArr[ind++] = i;
            }
        }

        for (int i : arr) {
            if (i%2!=0) {
                newArr[ind++] = i;
            }
        }

        print(newArr, "");
    }

    public void taskFour() {
        int n = scr.nextInt();
        int m = scr.nextInt();
        int[][] arr = fillArray(n, m);
        int count = 0;

        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {
                if ((i!=0 && arr[i][j] == arr[i-1][j]) || (j!=0 && arr[i][j]==arr[i][j-1])) {
                    count++;
                }
            }
        }

        println(count);
    }

    public void taskFive() {
        int m = scr.nextInt();
        int n = scr.nextInt();
        int[][] arr = fillArray(m, n);
        int k = scr.nextInt();
        int[][] newArr = new int[m][n-1];
        int fakeColumn;

        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                if (j==k) continue;
                fakeColumn = j<k?j:j-1;

                newArr[i][fakeColumn] = arr[i][j];
            }
        }

        print(newArr, "");
    }

    public void taskSix() {
        int m = scr.nextInt();
        int n = scr.nextInt();
        int[][] arr = fillArray(m, n);
        int maxSum = Integer.MIN_VALUE;
        int rowInd = 0;
        int columnInd = 0;
        int currentSum;

        for (int i=1; i<m; i++) {
            for (int j=1; j<n; j++) {
                currentSum = arr[i][j]+arr[i-1][j]+arr[i][j-1]+arr[i-1][j-1];

                if (currentSum > maxSum) {
                    maxSum = currentSum;
                    rowInd = i-1;
                    columnInd = j-1;
                }
            }
        }

        println("Сумма: " + maxSum);
        println("Строка: " + rowInd);
        println("Столбец: " + columnInd);
    }

    public void taskSeven() {
        int m = scr.nextInt();
        int n = scr.nextInt();
        int[][] arr = new int[m][n];
        int data = 0;

        for (int i=0; i<m; i++) {
            if (i%2==0) {
                for (int j=0; j<n; j++) {
                    arr[i][j] = ++data;
                }
            } else {
                for (int j=n-1; j>=0; j--) {
                    arr[i][j] = ++data;
                }
            }
        }

        print(arr, "");
    }
}