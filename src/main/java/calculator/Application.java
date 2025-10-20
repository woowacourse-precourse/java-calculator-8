package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        ResultPrinter printer = new ResultPrinter();

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = readLine();

        int result = calculator.calculate(input);
        printer.printResult(result);
    }
}
