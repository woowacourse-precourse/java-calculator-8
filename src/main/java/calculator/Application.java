package calculator;

public class Application {
    public static void main(String[] args) throws IllegalArgumentException {
        Calculator calculator = Calculator.createCalculatorFromInput();
        int sum = calculator.calculate();
        System.out.println("결과 : " + sum);
    }
}
