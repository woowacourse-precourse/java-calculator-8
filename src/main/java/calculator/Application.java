package calculator;

import calculator.app.CalculatorController;
import calculator.io.MissionUtilsConsoleAdapter;
import calculator.model.StringAddCalculator;
import calculator.model.StringParser;
import calculator.view.KoreanMessageFormatter;

public final class Application {
    public static void main(String[] args) {
        var io = new MissionUtilsConsoleAdapter();
        var controller = new CalculatorController(
                io, io,
                new StringParser(),
                new StringAddCalculator(),
                new KoreanMessageFormatter()
        );
        controller.run(); // 예외는 전파, 자연 종료
    }
}