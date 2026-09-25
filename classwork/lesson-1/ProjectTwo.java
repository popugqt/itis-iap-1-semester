public class ProjectTwo {
        public static void main(String[] args) {
                int numberOne = Integer.parseInt(args[0]);
                int numberTwo = Integer.parseInt(args[1]);

                float mean = (numberOne + numberTwo)/2.0f;

                System.out.println("Ср. Арифмитическое: " + mean);
        }
}
