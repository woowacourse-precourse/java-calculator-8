package calculator;

import config.CalculateConfig;
import io.InputHandler;
import io.OutputHandler;

public class Calculator implements CalculateRunnable {

    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;

    public Calculator(CalculateConfig calculateConfig) {
        this.inputHandler = calculateConfig.getInputHandler();
        this.outputHandler = calculateConfig.getOutputHandler();
    }

    @Override
    public void run() {
        outputHandler.showStartMessage();
        String result = inputHandler.getInput();
        outputHandler.showResult(result);
    }
}
