import java.util.Scanner;

public class HomeWork {
    public static void main(String[] args) {
        if (args.length<1) {
		    System.out.println("Используйте: java HomeWork N, где N - номер задачи");
            return;
        }
        
	    switch (Integer.parseInt(args[0])) {
		    case 1:
			    Task.one();
			    break;
		    case 2:
			    Task.two();
			    break;
		    case 3:
			    Task.three();
			    break;
		    case 4:
			    Task.four();
			    break;
		    case 5:
			    Task.five();
			    break;
		    case 6:
			    Task.six();
			    break;
		    case 7:
			    Task.seven();
			    break;
		    case 8:
			    Task.eight();
			    break;
		    case 9:
			    Task.nine();
			    break;
		    case 10:
			    Task.ten();
			    break;
		    default:
			    System.out.println("Вы указали неверный номер задания");
	    }

    }
}

class Task {
	static Scanner scnr = new Scanner(System.in);

	public static void one() {
		int n = Task.scnr.nextInt();

		for (int i=1; i<=n; i++) {
			System.out.print(n%i!=0?"":n+" ");
		}
	}

	public static void two() {
		int n = Task.abs(Task.scnr.nextInt());
		int x;
		int count = 0;

		for (int i=Task.length(n); i>1; i--) {
			x = n/Task.pow(10, i-1);
			n -= x*Task.pow(10, i-1);

			count += x%2==0?1:0;
		}

		System.out.println(count + (n%2==0?1:0));
	}

        public static void three() {
		int n = Task.abs(Task.scnr.nextInt());
		int x;
		int max = -1;

		for (int i=Task.length(n); i>1; i--) {
			x = n/Task.pow(10, i-1);
			n -= x*Task.pow(10, i-1);

			max = max>=x?max:x;
		}

		System.out.println(max);
	}

        public static void four() {
		int a = Task.scnr.nextInt();
		int n = Task.scnr.nextInt();

		System.out.println(n>1?Task.pow(a, n):a);
	}

        public static void five() {
		
	}

        public static void six() {}
        public static void seven() {}
        public static void eight() {}
        public static void nine() {}
        public static void ten() {}

	public static int pow(int x, int y) {
		for (int i=1; i<=y; i++) {
			x *= x;
		}

		return x;
	}

	public static int abs(int x) {
		return x>=0?x:-x;
	}

    public static int length(int x) {
		x = Task.abs(x);

		for (int i=1; i>0; i++) {
			if (x/Task.pow(10, i) == 0) {
				return i-1;
			}
		}

        return 0;
	}
}
