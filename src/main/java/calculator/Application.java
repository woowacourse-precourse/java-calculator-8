package calculator;


public class Application {
    public static void main(String[] args) {
        StringCalculator calculator = new StringCalculator();

        try {
            calculator.run();
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException();
        }
    }

}
