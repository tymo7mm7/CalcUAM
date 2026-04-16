package calculator;


import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class CalculatorTest {

    private static Calculator calculator;

    @BeforeClass
    public static void init() {
        calculator = new Calculator();
    }

    @Test
    public void CalculateRectCircTest() {
        Assert.assertEquals(8, calculator.CalculateRectCirc(2,2));
    }

    @Test
    public void CalculateRectAreaTest() {
        Assert.assertEquals(4, calculator.CalculateRectArea(2,2), 0);
    }

    @Test
    public void CalculateSquareAreaTest() {
        Assert.assertEquals(9, calculator.CalculateSquareArea(3), 0);
    }

    @Test
    public void CalculateSquareCircTest() {
        Assert.assertEquals(12, calculator.CalculateSquareCirc(3));
    }

    @Test
    public void powerTwoNumbersTest() {
        Assert.assertEquals(4, calculator.powerTwoNumbers(2,2), 0);
    }

    @Test
    public void sqrtTest() {
        Assert.assertEquals(2, calculator.sqrt(4), 0);
    }

    @Test
    public void CalculateTriangleCircTest() {
        Assert.assertEquals(10, calculator.CalculateTriangleCirc(1,3,6), 0);
    }

    @Test
    public void CalculateTriangleAreaTest() {
        Assert.assertEquals(9, calculator.CalculateTriangleArea(3, 6), 0);
    }

    @Test
    public void convertCelsiusToFarenheitTest() {
        Assert.assertEquals(50, calculator.convertCelsiusToFarenheit(10), 0);
    }

    @Test
    public void convertFarenheitToCelsiusTest() {
        Assert.assertEquals(6, calculator.convertFarenheitToCelsius(42), 0.5);
    }

    @Test
    public void convertFromMphToKphTest() {
        Assert.assertEquals(16, calculator.convertFromMphToKph(10), 0.11);
    }
    
    @Test
    public void factorialTest1() {
        Assert.assertEquals(1, calculator.factorial(0)); 
    }

    @Test
    public void factorialTest2() {
        Assert.assertEquals(2, calculator.factorial(2)); 
    }

    @Test
    public void factorialTest3() {
        Assert.assertEquals(120, calculator.factorial(5)); 
    }

    @Test
    public void fibbonacciTest1() {
        Assert.assertEquals(0, calculator.fibbonacci(0));
    }
    // 
    @Test
    public void fibbonacciTest2() {
        Assert.assertEquals(2, calculator.fibbonacci(3));
    }
    @Test
    public void findGCDTest1() {
        Assert.assertEquals(1, calculator.findGCD(1, 0));
    }
    @Test
    public void findGCDTest2() {
        Assert.assertEquals(1, calculator.findGCD(2,3));
    }
    @Test
    public void findLCMTest() {
        Assert.assertEquals(6, calculator.findLCM(2,3));
    }
    @Test
    public void isPrimeTest1() {
        Assert.assertEquals(false, calculator.isPrime(0));
    }

    @Test
    public void isPrimeTest3() {
        Assert.assertEquals(false, calculator.isPrime(4));
    }
    @Test
    public void isPrimeTest4() {
        Assert.assertEquals(true, calculator.isPrime(5));
    }
}
