package demo.parallel;

/**
 * A complex number is a number that can be expressed in the form a + b
 * i, where
 * a and b are real numbers and i is the imaginary unit, which satisfies the
 * equation i ^ 2 = -1. a is the real part and b is the imaginary part of the
 * complex number.
 * <p><i>
 * This source code is provided to illustrate the usage of a given feature
 * or technique and has been deliberately simplified. Additional steps
 * required for a production-quality application, such as security checks,
 * input validation and proper error handling, might not be present in
 * this sample code.</i>
 * @author Alexander Kouznetsov, Tristan Yan
 */
public class Complex {
    private double re; // the real part
    private double im; // the imaginary part

    public Complex(double real, double imag) {
        re = real;
        im = imag;
    }

    public double getRe() {
        return re;
    }

    public double getIm() {
        return im;
    }

    /**
     * Add operation.
     * @param b summand
     * @return new Complex object whose value is (this + b)
     */
    public Complex plus(Complex b) {
        return new Complex(re + b.re, im + b.im);
    }

    /**
     * Multiply operation.
     * @param b multiplier
     * @return new Complex object whose value is this * b
     */
    public Complex times(Complex b) {
        return new Complex(re * b.re - im * b.im, re * b.im + im * b.re);
    }

    /**
     * Subtract operation.
     * @param b subtrahend
     * @return new Complex object whose value is (this - b)
     */
    public Complex minus(Complex b) {
        return new Complex(re - b.re, im - b.im);
    }

    /**
     * Division operation.
     * @param b divisor
     * @return new Complex object whose value is this / b
     */
    public Complex div(Complex b) {
        double denominator = b.re * b.re + b.im * b.im;
        return new Complex(
                (re * b.re + im * b.im) / denominator,
                (im * b.re - re * b.im) / denominator
        );
    }

    /**
     * Power operation.
     * @param n exponent
     * @return new Complex object whose value is this ^ n
     */
    public Complex power(int n) {
        Complex result = new Complex(1, 0);
        Complex base = this;
        while (n != 0) {
            if ((n & 1) == 1) {
                result = result.times(base);
            }
            base = base.times(base);
            n >>= 1;
        }
        return result;
    }

    /**
     * Square of Complex object's length, we're using square of length to
     * eliminate the computation of square root
     * @return square of length
     */
    public double lengthSQ() {
        return re * re + im * im;
    }
}