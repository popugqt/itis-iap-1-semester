import java.util.ArrayList;

public class MyMath {
    public static final double PI = 3.14;
    private static final double TOLERANCE = 0.0001; 

    public static double sqrt(double c) {
        if (c < 0) {
            throw new Error("Ну ето ваще ужас");
        }

        if (c == 1) {
            return c;
        }
        
        double x = c/2.0;

        while (x>0) {
            double next = 0.5 * (x+c/x);
            
            if (abs(x-next)<=TOLERANCE) {
                return round(x, 4);
            }

            x=next;
        }

        return 0;
    }

    public static double abs(double c) {
        if (c < 0) {
            return -c;
        }

        return c;
    }

    public static double pow(double c, int power) {
        if (power < 0) {
            throw new Error("Не хочу");
        }

        if (power == 0) {
            return 1;
        }

        double result = 1.0;

        for (int i=0; i<power; i++) {
            result *= c;
        }

        return result;
    }

    public static double round(double c, int n) {
        if (n < 0) {
            throw new Error("Не");
        }
    
        if (n == 0) {
            return c;
        }
        
        double r = Math.pow(10.0, n);
        long result = (long) (c*r);
        
        return result/r;
    }
    
    public static int min(int valueOne, int valueTwo) {
        return valueOne>valueTwo?valueTwo:valueOne;
    }
    
    public static int[] getDivisors(int s) {
        ArrayList<Integer> divs = new ArrayList<>();
    
        for (int d=1; d <= (long) sqrt(s); d++) {
            if (s%d == 0) {
                if (!divs.contains(d)) {
                    divs.add(d);
                }
                if (!divs.contains(s/d)) {
                    divs.add(s/d);
                }
            }
        }
    
        int[] result = new int[divs.size()];
        for (int i = 0; i < divs.size(); i++) {
            result[i] = divs.get(i);
        }
        
        return result;
    }
}