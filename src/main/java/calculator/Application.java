package calculator;

import calculator.io.ConsoleInputHandler;
import calculator.io.ConsoleOutputHandler;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        ConsoleOutputHandler consoleOutputHandler = new ConsoleOutputHandler();
        ConsoleInputHandler consoleInputHandler = new ConsoleInputHandler();


        consoleOutputHandler.showCaculatorStart();
        String userInputStr = consoleInputHandler.getUserInput();
    }

}
