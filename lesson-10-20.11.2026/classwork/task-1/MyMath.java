public class MyMath {
    public static double sqrt(double s, double tolerance) {
        if (s == 0) {
            return 0.0;
        }

        double x = s > 1 ? s / 2 : 1.0;

        while (true) {
            double nextX = 0.5 * (x + s / x);

            if (abs(x - nextX) < tolerance) {
                return nextX;
            }

            x = nextX;
        }
    }

    public static double sqrt(double s) {
        return sqrt(s, 0.000005d);
    }

    public static double abs(double s) {
        if (s >= 0) {
            return s;
        }

        return -s;
    }

    public static double pow(double s, int n) {
        if (n < 0) {
            return 1 / pow(s, -n);
        }

        if (n == 0) {
            return 1;
        }

        double result = s;

        for (int i = 0; i < n - 1; i++) {
            result *= s;
        }

        return result;
    }
}
