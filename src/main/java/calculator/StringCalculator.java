package calculator;

import calculator.io.ConsoleInputHandler;
import calculator.io.ConsoleOutputHandler;

public class StringCalculator {

    public void startCalculator(){
        ConsoleOutputHandler consoleOutputHandler = new ConsoleOutputHandler();
        ConsoleInputHandler consoleInputHandler = new ConsoleInputHandler();

        consoleOutputHandler.showCaculatorStart();
        String userInputStr = consoleInputHandler.getUserInput();
    }
}
