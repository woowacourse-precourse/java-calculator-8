package calculator.common.config;

import calculator.common.delimiter.DelimiterResolver;
import calculator.controller.CalculatorApplication;
import calculator.model.service.StringAddCalculator;
import calculator.common.delimiter.StringSplitter;
import calculator.model.service.ExpressionCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public final class CalculatorAppConfig {

    private final CalculatorApplication calculatorApplication;

    public CalculatorAppConfig() {
        InputView inputView = getInputView();
        OutputView outputView = getOutputView();
        ExpressionCalculator calculator = getCalculator();
        calculatorApplication = new CalculatorApplication(inputView, outputView, calculator);
    }

    public CalculatorApplication getCalculatorApplication() {
        return calculatorApplication;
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
