public class ProjectFive {
        public static void main(String[] args) {
                int numberOne = Integer.parseInt(args[0]);
                int numberTwo = Integer.parseInt(args[1]);

                boolean result = numberOne == numberTwo;

		if (result) {
	                System.out.println("Числа равны");
		} else {
			System.out.println("Числа не равны");
		}
        }
}
