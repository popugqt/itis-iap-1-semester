public class ClassWork {

	public static void main(String[] args) {
		if (args.length == 0) {
			System.out.println("Нет аргументов");
			return;
		}

		int task = Integer.parseInt(args[0]);

		switch (task) {
			case 1: task1(args); break;
			case 2: task2(args); break;
			case 3: task3(args); break;
			case 4: task4(args); break;
			case 5: task5(args); break;
			case 6: task6(args); break;
			case 7: task7(args); break;
			case 8: task8(args); break;
			case 9: task9(args); break;
			case 10: task10(args); break;
			default: System.out.println("Нет такой задачи: " + task); break;
		}
	}

	private static void task1(String[] args) {
		int n = Integer.parseInt(args[1]);

		for (int i = 1; i <= n; i++) {
			System.out.println(i);
		}
		System.out.println();
	}

	private static void task2(String[] args) {
		int n = Integer.parseInt(args[1]);

		for (int i = 1; i <= n; i++) {
			if (i % 2 == 0) {
				System.out.println(i);
			}
		}
		System.out.println();
	}

	private static void task3(String[] args) {
		int n = Integer.parseInt(args[1]);
		int sum = 0;

		for (int i = 1; i <= n; i++) {
			sum += i;
		}

		System.out.println(sum);
	}

	private static void task4(String[] args) {
		int k = Integer.parseInt(args[1]);

		for (int i = 1; i <= 10; i++) {
			System.out.println(k*i);
		}
	}

	private static void task5(String[] args) {
		int n = Integer.parseInt(args[1]);
		int count = 0;

		if (n == 0) {
			count = 1;
		} else {
			while (n > 0) {
				count++;
				n /= 10;
			}
		}

		System.out.println(count);
	}

	private static void task6(String[] args) {
		int n = Integer.parseInt(args[1]);
		int sum = 0;

		while (n > 0) {
			sum += n%10;
			n /= 10;
		}

		System.out.println(sum);
	}

	private static void task7(String[] args) {
		int n = Integer.parseInt(args[1]);
		int reversed = 0;

		while (n > 0) {
			reversed = reversed*10 + n%10;
			n /= 10;
		}

		System.out.println(reversed);
	}

	private static void task8(String[] args) {
		int sum = 0;

		for (int i = 1; i < args.length; i++) {
			int x = Integer.parseInt(args[i]);
			if (x == 0) {
				break;
			}
			sum += x;
		}

		System.out.println(sum);
	}

	private static void task9(String[] args) {
		if (args.length < 2) {
			System.out.println("Нет чисел");
			return;
		}

		int prev = Integer.parseInt(args[1]);

		for (int i = 2; i < args.length; i++) {
			int current = Integer.parseInt(args[i]);

			if (current < prev) {
				System.out.println("Последовательность нарушена.");
				return;
			}

			prev = current;
		}

		System.out.println("Последовательность не нарушена.");
	}

	private static void task10(String[] args) {
		int n = Integer.parseInt(args[1]);
		int sum = 0;

		for (int i = 2; i <= n + 1 && i < args.length; i++) {
			int x = Integer.parseInt(args[i]);

			if (x <= 0) {
				continue;
			}

			sum += x;
		}

		System.out.println(sum);
	}
}