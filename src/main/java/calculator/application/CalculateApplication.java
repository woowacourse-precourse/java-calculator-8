package calculator.application;

import calculator.config.AppConfig;
import calculator.divider.InputDivider;
import calculator.domain.NumbersToCalculate;
import calculator.domain.Parser;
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
        Parser parser = makeParsers(parsingTarget);
        NumbersToCalculate numbersToCalculate = doParse(parsingTarget, parser);
        Integer sumOfNumbers = numbersToCalculate.getSumOfNumbers();
        printer.print("결과 : " + sumOfNumbers);
    }

    private Parser makeParsers(String parsingTarget) {
        Parser parser = new Parser();
        parser.addCustomParser(parsingTarget);
        return parser;
    }

    private NumbersToCalculate doParse(String parsingTarget, Parser parser) {
        InputDivider inputDivider = new InputDivider(parser);
        List<Integer> separatedNumbers = inputDivider.separateByParsers(parsingTarget);
        return new NumbersToCalculate(separatedNumbers);
    }
}
