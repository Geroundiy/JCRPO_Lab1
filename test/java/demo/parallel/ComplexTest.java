package demo.parallel;

import org.junit.Test;

import static org.junit.Assert.*;

public class ComplexTest {
    private static final double DELTA = 0.0001;

    @Test
    public void testPlus() {
        Complex a = new Complex(1, 2);
        Complex b = new Complex(3, 4);
        Complex result = a.plus(b);
        assertEquals(4, result.getRe(), DELTA);
        assertEquals(6, result.getIm(), DELTA);
    }

    @Test
    public void testMinus() {
        Complex a = new Complex(5, 6);
        Complex b = new Complex(3, 4);
        Complex result = a.minus(b);
        assertEquals(2, result.getRe(), DELTA);
        assertEquals(2, result.getIm(), DELTA);
    }

    @Test
    public void testTimes() {
        Complex a = new Complex(2, 3);
        Complex b = new Complex(4, 5);
        Complex result = a.times(b);
        assertEquals(2*4 - 3*5, result.getRe(), DELTA);
        assertEquals(2*5 + 3*4, result.getIm(), DELTA);
    }

    @Test
    public void testDiv() {
        Complex a = new Complex(4, 8);
        Complex b = new Complex(2, 2);
        Complex result = a.div(b);
        assertEquals(3, result.getRe(), DELTA);
        assertEquals(1, result.getIm(), DELTA);
    }

    @Test
    public void testPower() {
        Complex a = new Complex(2, 3);

        // Test power of 2
        Complex result2 = a.power(2);
        Complex expected2 = a.times(a);
        assertEquals(expected2.getRe(), result2.getRe(), DELTA);
        assertEquals(expected2.getIm(), result2.getIm(), DELTA);

        // Test power of 3
        Complex result3 = a.power(3);
        Complex expected3 = a.times(a).times(a);
        assertEquals(expected3.getRe(), result3.getRe(), DELTA);
        assertEquals(expected3.getIm(), result3.getIm(), DELTA);

        // Test power of 0
        Complex result0 = a.power(0);
        assertEquals(1, result0.getRe(), DELTA);
        assertEquals(0, result0.getIm(), DELTA);

        // Test power of 1
        Complex result1 = a.power(1);
        assertEquals(a.getRe(), result1.getRe(), DELTA);
        assertEquals(a.getIm(), result1.getIm(), DELTA);
    }

    @Test
    public void testLengthSQ() {
        Complex a = new Complex(3, 4);
        assertEquals(25, a.lengthSQ(), DELTA);
    }
}