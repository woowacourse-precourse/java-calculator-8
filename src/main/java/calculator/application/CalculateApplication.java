package calculator.application;

import calculator.config.AppConfig;
import calculator.divider.InputDivider;
import calculator.domain.Numbers;
import calculator.domain.Delimiters;
import java.util.List;

public class CalculateApplication {

    private final Printer printer;
    private final Reader reader;

    public CalculateApplication(AppConfig appConfig) {
        this.printer = appConfig.printer();
        this.reader = appConfig.reader();
    }

    public void run() {
        printer.print("덧셈할 문자열을 입력해 주세요.");
        String parsingTarget = reader.read();
        Delimiters delimiters = makeParsers(parsingTarget);
        Numbers numbers = doParse(parsingTarget, delimiters);
        Integer sumOfNumbers = numbers.getSumOfNumbers();
        printer.print("결과 : " + sumOfNumbers);
    }

    private Delimiters makeParsers(String parsingTarget) {
        Delimiters delimiters = new Delimiters();
        delimiters.addCustomDelimiter(parsingTarget);
        return delimiters;
    }

    private Numbers doParse(String parsingTarget, Delimiters delimiters) {
        InputDivider inputDivider = new InputDivider(delimiters);
        List<Integer> separatedNumbers = inputDivider.separateByParsers(parsingTarget);
        return new Numbers(separatedNumbers);
    }
}
