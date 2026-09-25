public class ProjectFour {
        public static void main(String[] args) {
                int numberOne = Integer.parseInt(args[0]);
                int numberTwo = Integer.parseInt(args[1]);

                if (numberOne > numberTwo) {
			System.out.println("Максимальное число: " + numberOne + ", минимальное число: " + numberTwo);
		} else if (numberOne < numberTwo) {
			System.out.println("Максимальное число: " + numberTwo + ", минимальное число: " + numberOne);
		} else {
			System.out.println("Числа равны");
		}
        }
}
