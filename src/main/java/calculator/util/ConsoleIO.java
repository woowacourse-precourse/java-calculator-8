package calculator.util;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleIO {
    public static String read() {
        return Console.readLine();
    }

    public static void print(String message) {
        System.out.println(message);
    }
}