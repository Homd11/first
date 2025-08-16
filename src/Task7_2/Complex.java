package Task7_2;
import java.math.BigDecimal;

class Complex<T extends BigDecimal, R extends BigDecimal> {

    private T r;
    private R i;

    public Complex(T rr, R ii) {
        this.r = rr;
        this.i = ii;
    }

    public T getReal() {
        return r;
    }

    public R getImaginary() {
        return i;
    }

    @SuppressWarnings("unchecked")
    public Complex<T, R> add(Complex<T, R> other) {
        return new Complex<>((T) (this.r.add(other.r)), (R) (this.i.add(other.i)));
    }

    @SuppressWarnings("unchecked")
    public Complex<T, R> subtract(Complex<T, R> other) {
        return new Complex<>((T) (this.r.subtract(other.r)), (R) (this.i.subtract(other.i)));
    }

    @SuppressWarnings("unchecked")
    public Complex<T, R> multiply(Complex<T, R> other) {
        return new Complex<>((T) (this.r.multiply(other.r)), (R) (this.i.multiply(other.i)));
    }

    @SuppressWarnings("unchecked")
    public static <T extends BigDecimal, R extends BigDecimal> Complex<T, R> add(Complex<T, R> c1, Complex<T, R> c2) {
        return new Complex<>((T) (c1.getReal().add(c2.getReal())), (R) (c1.getImaginary().add(c2.getImaginary())));
    }

    @SuppressWarnings("unchecked")
    public static <T extends BigDecimal, R extends BigDecimal> Complex<T, R> subtract(Complex<T, R> c1, Complex<T, R> c2) {
        return new Complex<>((T) (c1.getReal().subtract(c2.getReal())), (R) (c1.getImaginary().subtract(c2.getImaginary())));
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer().append(r);
        sb.append('+');
        return sb.append(i).append('i').toString();
    }
}
