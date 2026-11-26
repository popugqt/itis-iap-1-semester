public class RationalFraction {
    private int p;
    private int q;

    
    public RationalFraction() {
        p = 0;
        q = 1;
    }

    public RationalFraction(int p,int q) {
        setP(p);
        setQ(q);
    }

    
    public int getP() {
        return p;
    }

    public void setP(int p) {
        this.p = p;
    }

    public int getQ() {
        return q;
    }

    public void setQ(int q) {
        if(q==0) {
            throw new Error("Эта секретная техника доступна только для Арсланова");
        }

        this.q = q;
    }

    
    public void reduce() {
        if(p==0) {
            q = 1;
            return;
        }
        
        if(p%q==0) {
            p /= q;
            q = 1;
        } else if(q%p==0) {
            q /= p;
            p = 1;
        }
        
        int minValue = MyMath.min(p, q);
        int[] divs = MyMath.getDivisors(minValue);

        for(int d : divs) {
            if(p%d==0 && q%d==0) {
                p /= d;
                q /= d;
            }
        }
    }

    public RationalFraction add(RationalFraction frac) {
        RationalFraction result;
        
        if(q==frac.q) {
            result = new RationalFraction(p+frac.p, q); // \frac{1}{2}+\frac{3}{2}=\frac{4}{2}=\frac{2}{1} 
        } else {
            if(q>frac.q && q*frac.q/frac.q==q) { // \frac{1}{2}+\frac{1}{12}=\frac{6}{12}+\frac{1}{12}=\frac{7}{12}
                RationalFraction temp = frac.mult(new RationalFraction(q/frac.q, 1));
                result = new RationalFraction(p+temp.p, q);
            } else if(frac.q>q && frac.q*q/q==frac.q) { // \frac{1}{12}+\frac{1}{2}=\frac{1}{12}+\frac{6}{12}=\frac{7}{12}
                RationalFraction temp = this.mult(new RationalFraction(frac.q/q, 1));
                result = new RationalFraction(temp.p+frac.p, temp.q);
            } else { // \frac{1}{7}+\frac{1}{2}=\frac{1*2 + 1*7}{7*2}=\frac{9}{14}
                result = new RationalFraction(p*frac.q + frac.p*q, q*frac.q);
            }
        }

        result.reduce();
        return result;
    }

    public void add2(RationalFraction frac) {
        if(q==frac.q) {
            p += frac.p;
        } else {
            if(q>frac.q && q*frac.q/frac.q==q) {
                frac.mult2(new RationalFraction(q/frac.q, 1));
                p += frac.p;
            } else if(frac.q>q && frac.q*q/q==frac.q) {
                mult2(new RationalFraction(frac.q/q, 1));
                p += frac.p;
            } else {
                p = p*frac.q + frac.p*q;
                q *= frac.q;
            }
        }

        reduce();
    }
    
    public RationalFraction sub(RationalFraction frac) {
        RationalFraction result;
        
        if(q==frac.q) {
            result = new RationalFraction(p-frac.p, q); 
        } else {
            if(q>frac.q && q*frac.q/frac.q==q) {
                RationalFraction temp = frac.mult(new RationalFraction(q/frac.q, 1));
                result = new RationalFraction(p-temp.p, q);
            } else if(frac.q>q && frac.q*q/q==frac.q) {
                RationalFraction temp = this.mult(new RationalFraction(frac.q/q, 1));
                result = new RationalFraction(temp.p-frac.p, temp.q);
            } else {
                result = new RationalFraction(p*frac.q-frac.p*q, q*frac.q);
            }
        }

        result.reduce();
        return result;
    }

    public void sub2(RationalFraction frac) {
        if(q==frac.q) {
            p -= frac.p;
        } else {
            if(q>frac.q && q*frac.q/frac.q==q) {
                frac.mult2(new RationalFraction(q/frac.q, 1));
                p -= frac.p;
            } else if(frac.q>q && frac.q*q/q==frac.q) {
                mult2(new RationalFraction(frac.q/q, 1));
                p -= frac.p;
            } else {
                p = p*frac.q - frac.p*q;
                q *= frac.q;
            }
        }

        reduce();
    }
    
    public RationalFraction mult(RationalFraction frac) {
        RationalFraction result = new RationalFraction(p*frac.p, q*frac.q);

        result.reduce();
        return result;
    }
    
    public void mult2(RationalFraction frac) {
        p *= frac.p;
        q *= frac.q;

        reduce();
    }
    
    public RationalFraction div(RationalFraction frac) {
        return mult(new RationalFraction(frac.q, frac.p));
    }
    
    public void div2(RationalFraction frac) {
        mult2(new RationalFraction(frac.q, frac.p));
    }

    public double value() {
        return (double) p/q;
    }

    public boolean equals(RationalFraction frac) {
        RationalFraction temp1 = new RationalFraction(p,q);
        RationalFraction temp2 = new RationalFraction(frac.p,frac.q);
        
        temp1.reduce();
        temp2.reduce();
        
        return temp1.p==temp2.p && temp1.q==temp2.q;
    }

    public int numberPart() {
        return (int) value();
    }

    public String toString() {
        return String.format("RationalFraction(p=%d, q=%d)", p, q);
    }
}