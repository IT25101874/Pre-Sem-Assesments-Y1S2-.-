public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        int val1 = calc.multiply(3, 4);
        int val2 = calc.multiply(5, 7);
        int sum1 = calc.add(val1, val2);
        int result1 = calc.square(sum1);
        System.out.println(result1);

        int sumA = calc.add(4, 7);
        int sqA = calc.square(sumA);
        int sumB = calc.add(8, 3);
        int sqB = calc.square(sumB);
        int result2 = calc.add(sqA, sqB);
        System.out.println(result2);
    }
}