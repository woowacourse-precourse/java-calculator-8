package calculator.util;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleIO {
    public String read() {
        return Console.readLine();
    }

    public void print(String message) {
        System.out.println(message);
    }
}