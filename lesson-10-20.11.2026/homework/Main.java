import java.util.Scanner;

public class Main {
    private static Scanner scr = new Scanner(System.in);
    private static String border = "=".repeat(10);

    public static void test(Runnable test, int number, String name) {
        print(String.format("%s START TEST %d - %-10s %s", border, number, name, border));
        test.run();
        print(String.format("%s  END  TEST %d - %-10s %s%n%n", border, number, name, border));
    }

    public static void print(String message) {
        System.out.println(message);
    }

    public static void print(Object obj) {
        print(obj.toString());
    }
    
    public static void main(String[] args) {
        test(Main::testVector2D, 1, "Vector2D");
        test(Main::testRationalFraction, 2, "RationalFraction");
        test(Main::testComplexNumber, 3, "ComplexNumber");
        test(Main::testMatrix2x2, 4, "Matrix2x2");
    }

    public static void testVector2D() {
        Vector2D v1 = new Vector2D();
        Vector2D v2 = new Vector2D(3, 4);
        Vector2D v3 = new Vector2D(1.5, -2.5);
        
        print(v1);
        print(v2);
        print(v3);
        
        print(v1.length());
        print(v2.length());
        
        Vector2D sum = v2.add(v3);
        print(sum);
        
        Vector2D v4 = new Vector2D(1, 1);
        v4.add2(v2);
        print(v4);
        
        Vector2D diff = v2.sub(v3);
        print(diff);
        
        Vector2D v5 = new Vector2D(10, 10);
        v5.sub2(v2);
        print(v5);
        
        Vector2D mult = v2.mult(2);
        print(mult);
        
        Vector2D v6 = new Vector2D(2, 3);
        v6.mult2(3);
        print(v6);
        
        print(v2.scalarProduct(v3));
        
        Vector2D a = new Vector2D(1, 0);
        Vector2D b = new Vector2D(0, 1);
        print(a.cos(b));
        print(a.cos(new Vector2D(5, 0)));
        
        print(v2.equals(new Vector2D(3, 4)));
        print(v2.equals(v3));
    }

    public static void testRationalFraction() {
        RationalFraction f1 = new RationalFraction();
        RationalFraction f2 = new RationalFraction(1, 2);
        RationalFraction f3 = new RationalFraction(3, 4);
        RationalFraction f4 = new RationalFraction(2, 4);
        RationalFraction f5 = new RationalFraction(6, 8);
        
        print(f1);
        print(f2);
        print(f3);
        
        print(f2.value());
        print(f3.value());
        
        RationalFraction sum = f2.add(f3);
        print(sum);
        
        RationalFraction f6 = new RationalFraction(1, 3);
        f6.add2(new RationalFraction(1, 6));
        print(f6);
        
        RationalFraction diff = f3.sub(f2);
        print(diff);
        
        RationalFraction f7 = new RationalFraction(5, 6);
        f7.sub2(new RationalFraction(1, 3));
        print(f7);
        
        RationalFraction prod = f2.mult(f3);
        print(prod);
        
        RationalFraction f8 = new RationalFraction(2, 5);
        f8.mult2(new RationalFraction(3, 7));
        print(f8);
        
        RationalFraction quot = f2.div(f3);
        print(quot);
        
        RationalFraction f9 = new RationalFraction(3, 4);
        f9.div2(new RationalFraction(1, 2));
        print(f9);
        
        print(f2.equals(f4));
        print(f3.equals(f5));
        print(f2.equals(f3));
        
        print(f3.numberPart());
        print(new RationalFraction(7, 2).numberPart());
        print(new RationalFraction(-3, 2).numberPart());
        
        RationalFraction f10 = new RationalFraction(4, 6);
        f10.reduce();
        print(f10);
        
        RationalFraction f11 = new RationalFraction(0, 5);
        f11.reduce();
        print(f11);
    }

    public static void testComplexNumber() {
        ComplexNumber c1 = new ComplexNumber();
        ComplexNumber c2 = new ComplexNumber(3, 4);
        ComplexNumber c3 = new ComplexNumber(-1, 2);
        ComplexNumber c4 = new ComplexNumber(0, -5);
        ComplexNumber c5 = new ComplexNumber(2, 0);
        
        print(c1);
        print(c2);
        print(c3);
        print(c4);
        print(c5);
        
        print(c2.length());
        print(c1.length());
        print(c4.length());
        
        ComplexNumber sum = c2.add(c3);
        print(sum);
        
        ComplexNumber c6 = new ComplexNumber(1, 1);
        c6.add2(new ComplexNumber(2, 3));
        print(c6);
        
        ComplexNumber diff = c2.sub(c3);
        print(diff);
        
        ComplexNumber c7 = new ComplexNumber(5, 5);
        c7.sub2(new ComplexNumber(2, 3));
        print(c7);
        
        ComplexNumber mult = c2.multNumber(2);
        print(mult);
        
        ComplexNumber c8 = new ComplexNumber(1, 2);
        c8.multNumber2(3);
        print(c8);
        
        ComplexNumber prod = c2.mult(c3);
        print(prod);
        
        ComplexNumber c9 = new ComplexNumber(1, 1);
        c9.mult2(new ComplexNumber(2, 2));
        print(c9);
        
        ComplexNumber quot = c2.div(c3);
        print(quot);
        
        ComplexNumber c10 = new ComplexNumber(4, 2);
        c10.div2(new ComplexNumber(1, -1));
        print(c10);
        
        print(c2.arg());
        print(c5.arg());
        print(c4.arg());
        
        ComplexNumber pow = c2.pow(2);
        print(pow);
        
        ComplexNumber c11 = new ComplexNumber(1, 1);
        print(c11.pow(3));
        
        print(c2.equals(new ComplexNumber(3, 4)));
        print(c2.equals(c3));
        
        ComplexNumber c12 = new ComplexNumber(-2, 3);
        ComplexNumber c13 = new ComplexNumber(-2, 3);
        print(c12.equals(c13));
    }

    public static void testMatrix2x2() {
        Matrix2x2 m1 = new Matrix2x2();
        Matrix2x2 m2 = new Matrix2x2(5);
        Matrix2x2 m3 = new Matrix2x2(new double[][]{{1, 2}, {3, 4}});
        Matrix2x2 m4 = new Matrix2x2(1, 2, 3, 4);
        Matrix2x2 m5 = new Matrix2x2(2, 0, 0, 2);
        
        print(m1);
        print(m2);
        print(m3);
        print(m4);
        
        print(m3.det());
        print(m1.det());
        
        Matrix2x2 sum = m3.add(m4);
        print(sum);
        
        Matrix2x2 m6 = new Matrix2x2(1, 1, 1, 1);
        m6.add2(m3);
        print(m6);
        
        Matrix2x2 diff = m4.sub(m3);
        print(diff);
        
        Matrix2x2 m7 = new Matrix2x2(5, 5, 5, 5);
        m7.sub2(m3);
        print(m7);
        
        Matrix2x2 mult = m3.multNumber(2);
        print(mult);
        
        Matrix2x2 m8 = new Matrix2x2(1, 2, 3, 4);
        m8.multNumber2(3);
        print(m8);
        
        Matrix2x2 prod = m3.mult(m5);
        print(prod);
        
        Matrix2x2 m9 = new Matrix2x2(1, 2, 3, 4);
        m9.mult2(m5);
        print(m9);
        
        Matrix2x2 m10 = new Matrix2x2(1, 2, 3, 4);
        m10.transpon();
        print(m10);
        
        Matrix2x2 inv = m3.inverseMatrix();
        print(inv);
        
        Matrix2x2 invCheck = m3.mult(inv);
        print(invCheck);
        
        Matrix2x2 m11 = new Matrix2x2(2, 4, 6, 8);
        print(m11.equivalentDiagonal());
        
        Matrix2x2 m12 = new Matrix2x2(0, 0, 0, 0);
        print(m12.equivalentDiagonal());
        
        Vector2D v = new Vector2D(1, 2);
        Vector2D result = m3.multVector(v);
        print(result);
        
        Matrix2x2 singular = new Matrix2x2(1, 2, 2, 4);
        print(singular.inverseMatrix());
    }
}