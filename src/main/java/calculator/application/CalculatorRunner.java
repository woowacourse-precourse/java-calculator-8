package calculator.application;

import calculator.io.ConsoleInput;
import calculator.io.ConsoleOutput;
import calculator.service.CalculateService;

public class CalculatorRunner {
    public void run() {
        ConsoleInput consoleInput = new ConsoleInput();
        ConsoleOutput consoleOutput = new ConsoleOutput();

        try {
            System.out.println("덧셈할 문자열을 입력해 주세요.");
            String input = consoleInput.readLine();

            CalculateService service = new CalculateService();
            int calculate = service.calculate(input);

            consoleOutput.println("결과 : " + calculate);
        } catch (IllegalArgumentException e) {
            consoleOutput.println("오류: " + e.getMessage());
            System.exit(1);
        }
    }
}
