package calculator;

import calculator.view.View;

public class Application {
    public static void main(String[] args) {
        new Application().run();
    }

    private void run() {
        View view = new View();

        try {
            String input = view.readInput();
            int result = Calculator.calculate(input);
            view.printResult(result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
}
