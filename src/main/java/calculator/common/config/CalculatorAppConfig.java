package calculator.common.config;

import calculator.model.delimiter.DelimiterResolver;
import calculator.controller.CalculatorController;
import calculator.model.service.StringAddCalculator;
import calculator.model.splitter.StringSplitter;
import calculator.model.service.ExpressionCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public final class CalculatorAppConfig {

    private final CalculatorController calculatorController;

    public CalculatorAppConfig() {
        InputView inputView = getInputView();
        OutputView outputView = getOutputView();
        ExpressionCalculator calculator = getCalculator();
        calculatorController = new CalculatorController(inputView, outputView, calculator);
    }

    public CalculatorController getCalculatorApplication() {
        return calculatorController;
    }

    private InputView getInputView() {
        return new InputView();
    }

    private OutputView getOutputView() {
        return new OutputView();
    }

    private StringAddCalculator getCalculator() {
        return new StringAddCalculator(getStringSplitter());
    }

    private StringSplitter getStringSplitter() {
        return new StringSplitter(getDelimiterResolver());
    }

    private DelimiterResolver getDelimiterResolver() {
        return new DelimiterResolver();
    }
}
