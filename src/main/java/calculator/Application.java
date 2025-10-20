package calculator;

import calculator.domain.Expression;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    private final InputView inputView;
    private final OutputView outputView;
    
    public Application(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }
    
    public void run() {
        String input = inputView.readExpression();
        Expression expression = new Expression(input);
        int result = expression.sum();
        outputView.printResult(result);
    }
    
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Application app = new Application(inputView, outputView);
        
        app.run();
    }
}
