package config;

import io.InputHandler;
import io.OutputHandler;

public class CalculateConfig {
    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;

    public CalculateConfig(InputHandler inputHandler, OutputHandler outputHandler) {
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
    }

    public InputHandler getInputHandler() {
        return inputHandler;
    }

    public OutputHandler getOutputHandler() {
        return outputHandler;
    }
}
