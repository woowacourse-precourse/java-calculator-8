package calculator;

import model.domain.Number;
import model.domain.UserInputString;
import model.service.CalculatorService;
import model.service.NumberExtractorService;
import view.InputView;
import view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        UserInputString inputString = UserInputString.from(inputView.getUserInput());
        NumberExtractorService numberExtractor = new NumberExtractorService(inputString);
        CalculatorService calculator = new CalculatorService(numberExtractor.extractNumbers());
        Number result = calculator.sum();
        OutputView outputView = new OutputView(result);
        outputView.showOutput();
    }
}
