package Task7_2;

import java.math.BigDecimal;


    public class Main {
        public static void main(String[] args) {
            Complex<BigDecimal, BigDecimal> c1 = new Complex<>(new BigDecimal("2.5"), new BigDecimal("4.0"));
            Complex<BigDecimal, BigDecimal> c2 = new Complex<>(new BigDecimal("1.5"), new BigDecimal("2.0"));

            System.out.println("c1 = " + c1);
            System.out.println("c2 = " + c2);
            System.out.println("---------------------------------");

            Complex<BigDecimal, BigDecimal> sumInstance = c1.add(c2);
            System.out.println("c1 + c2 (instance) = " + sumInstance);

            Complex<BigDecimal, BigDecimal> sumStatic = Complex.add(c1, c2);
            System.out.println("c1 + c2 (static)   = " + sumStatic);
            System.out.println("---------------------------------");

            Complex<BigDecimal, BigDecimal> diffInstance = c1.subtract(c2);
            System.out.println("c1 - c2 (instance) = " + diffInstance);

            Complex<BigDecimal, BigDecimal> diffStatic = Complex.subtract(c1, c2);
            System.out.println("c1 - c2 (static)   = " + diffStatic);
            System.out.println("---------------------------------");

            Complex<BigDecimal, BigDecimal> prodInstance = c1.multiply(c2);
            System.out.println("c1 * c2 (instance) = " + prodInstance);
            System.out.println("NOTE: This is component-wise multiplication.");
        }
    }

