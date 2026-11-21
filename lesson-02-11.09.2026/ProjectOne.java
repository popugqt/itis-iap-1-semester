public class ProjectOne {
	public static void main(String[] args) {
		int numberOne = Integer.parseInt(args[0]);
		int numberTwo = Integer.parseInt(args[1]);

		int sum = numberOne+numberTwo;
		int multiplier = numberOne*numberTwo;

		System.out.println("Сумма: " + sum);
		System.out.println("Произведение: " + multiplier);
	}
}
