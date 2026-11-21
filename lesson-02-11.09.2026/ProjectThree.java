public class ProjectThree {
        public static void main(String[] args) {
                int numberOne = Integer.parseInt(args[0]);
                int numberTwo = Integer.parseInt(args[1]);

		int resultOne = numberOne/numberTwo;
		double resultTwo = (double) numberOne / numberTwo;

		boolean result = resultOne == resultTwo;

                System.out.println("Результат деления целочисленных чисел: " + resultOne);
		System.out.println("Результат деления double чисел: " + resultTwo);
		System.out.println("Результат сравнения поделенных чисел: " + result);
        }
}
