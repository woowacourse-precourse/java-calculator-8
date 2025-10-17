package calculator.config;

import calculator.controller.CalculatorController;

import calculator.model.StringCalculator;
import calculator.service.CalculatorService;
import calculator.validator.DefaultInputValidator;
import calculator.validator.InputValidator;
import calculator.view.InputView;
import calculator.view.OutputView;
import parser.DefaultInputParser;
import parser.InputParser;


public class AppConfig {
    private AppConfig() {}

    private static class Holder {
        private static final AppConfig INSTANCE = new AppConfig();
    }

    public static AppConfig getInstance() {
        return Holder.INSTANCE;
    }

    private final InputValidator inputValidator = new DefaultInputValidator();
    private final InputParser inputParser = new DefaultInputParser();
    private final StringCalculator stringCalculator = new StringCalculator();
    private final CalculatorService calculatorService = new CalculatorService(inputValidator, inputParser, stringCalculator);
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final CalculatorController calculatorController =
            new CalculatorController(calculatorService, inputView, outputView);

    public CalculatorController calculatorController() { return calculatorController; }
}