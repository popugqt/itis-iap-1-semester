public class ProjectSeven {
        public static void main(String[] args) {
                int numberOne = Integer.parseInt(args[0]);
                int numberTwo = Integer.parseInt(args[1]);
                int numberThree = Integer.parseInt(args[2]);

                int max;
                int median;

                if (numberOne > numberTwo) {
                        max = numberOne;

                        if (numberTwo > numberThree) {
                                median = numberTwo;
                        } else {
                                median = numberThree;
                        }
                } else if (numberTwo > numberThree && numberTwo > numberOne) {
                        max = numberTwo;

                        if (numberOne > numberThree) {
                                median = numberOne;
                        } else {
                                median = numberThree;
                        }
                } else {
                        max = numberThree;

                        if (numberOne > numberTwo) {
                                median = numberOne;
                        } else {
                                median = numberTwo;
                        }
                }

                System.out.println("Максимальное: " + max);
                System.out.println("Медиана: " + median);
        }
}
