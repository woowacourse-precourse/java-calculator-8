package calculator;

import calculator.app.CalculatorController;
import calculator.io.MissionUtilsConsoleAdapter;
import calculator.model.StringAddCalculator;
import calculator.model.StringParser;
import calculator.view.KoreanMessageFormatter;

public class Application {
    public static void main(String[] args) {
        var io = new MissionUtilsConsoleAdapter();
        var controller = new CalculatorController(
                io, io, new StringParser(), new StringAddCalculator(), new KoreanMessageFormatter());
        try {
            controller.run();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
}