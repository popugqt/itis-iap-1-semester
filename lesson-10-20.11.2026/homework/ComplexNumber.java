public class ComplexNumber {
    private double re;
    private double im;


    public ComplexNumber() {
        re = 0.0;
        im = 0.0;
    }

    public ComplexNumber(double re, double im) {
        this.re = re;
        this.im = im;
    }


    public double getRe() {
        return re;
    }

    public void setRe(double re) {
        this.re = re;
    }

    public double getIm() {
        return im;
    }

    public void setIm(double im) {
        this.im = im;
    }


    public ComplexNumber add(ComplexNumber num) {
        return new ComplexNumber(re+num.re, im+num.re);
    }

    public void add2(ComplexNumber num) {
        re += num.re;
        im += num.im;
    }

    public ComplexNumber sub(ComplexNumber num) {
        return new ComplexNumber(re-num.re, im-num.im);
    }

    public void sub2(ComplexNumber num) {
        re -= num.re;
        im -= num.im;
    }

    public ComplexNumber multNumber(double x) {
        return new ComplexNumber(re*x, im*x);
    }

    public void multNumber2(double x) {
        re *= x;
        im *= x;
    }
    
    public ComplexNumber mult(ComplexNumber num) { // (a+bi)(c+di)=ac+bci+adi+bdi^2=(ac-bd)+(bc+ad)i
        return new ComplexNumber(re*num.re - im*num.im, im*num.re + re*num.im);
    }

    public void mult2(ComplexNumber num) {
        re = re*num.re - im*num.im;
        im = im*num.re + re*num.im;
    }

    public ComplexNumber div(ComplexNumber num) {
        /*
        \frac{a+bi}{c+di}=\frac{(a+bi)(c-di)}{(c+di)(c-di)}=
        =\frac{ac+bci-adi+bd}{c^2+d^2}=\frac{(ac+bd)+(bc-ad)i}{c^2+d^2}=
        =\frac{ac+bd}{c^2+d^2}+\frac{bc-ad}{c^2+d^2}i
        */
        if (num.re == 0 && num.im == 0) {
            throw new Error("Nya, this is so bad T_T");
        }

        double q = MyMath.pow(num.re, 2) + MyMath.pow(num.im, 2);

        return new ComplexNumber(
            (re*num.re + im*num.im)/q,
            (im*num.re - re*num.im)/q
        );
    }

    public void div2(ComplexNumber num) {
        if (num.re == 0 && num.im == 0) {
            throw new Error("Nya, this is so bad T_T");
        }
        
        double q = MyMath.pow(num.re, 2) + MyMath.pow(num.im, 2);

        re = (re*num.re + im*num.im)/q;
        im = (im*num.re - re*num.im)/q;
    }

    public double length() {
        return MyMath.sqrt(MyMath.pow(re, 2) + MyMath.pow(im, 2));
    }

    public double arg() {
        return Math.atan(im/re);
    }

    public ComplexNumber pow(double power) {
        double r = Math.pow(length(), power);
        return new ComplexNumber(Math.cos(arg()*power)*r, Math.sin(arg()*power)*r);
    }

    public boolean equals(ComplexNumber num) {
        return re==num.re && im==num.im;
    }

    public String toString() {
        if (im == 0) {
            return ""+re;
        } else if (re == 0) {
            return im+"i";
        } else if (im > 0) {
            return String.format("%.1f + %.1fi", re, im);
        } else {
            return String.format("%.1f - %.1fi", re, -im);
        }
    }
}
