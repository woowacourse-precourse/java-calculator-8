package calculator;

import calculator.domain.StringCalculator;
import calculator.io.Printer;
import calculator.io.Reader;

public class Application {
    public static void main(String[] args) {
        StringCalculator calculator = new StringCalculator();

        introMessage();

        int result = run(calculator);

        printResult(result);
    }

    private static void printResult(int result) {
        Printer.printFormatMessage("결과 : %s", result);
    }

    private static int run(StringCalculator calculator) {
        String userInput = Reader.readLine();

        int result = calculator.add(userInput);
        return result;
    }

    private static void introMessage() {
        Printer.printMessage("덧셈할 문자열을 입력해 주세요.");
        Printer.printNewLine();
    }
}
