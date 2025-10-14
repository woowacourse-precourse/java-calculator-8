package calculator.application;

import calculator.config.AppConfig;
import calculator.divider.InputDivider;

public class CalculateApplication {

    private final Printer printer;
    private final Reader reader;

    public CalculateApplication(AppConfig appConfig) {
        this.printer = appConfig.printer();
        this.reader = appConfig.reader();
    }

    public void run() {
        printer.print("덧셈할 문자열을 입력해 주세요.");
        String input = reader.read();
        InputDivider inputDivider = new InputDivider();
        inputDivider.setDelimiters(input);
        inputDivider.setNumbers(input);
        printer.print("결과 : " + inputDivider.getNumbers().getSumOfNumbers());
    }
}
