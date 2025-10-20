package calculator.io;

import camp.nextstep.edu.missionutils.Console;
import java.util.Scanner;

public class ConsoleInputReader implements InputReader {
    public String readLine() {
        return Console.readLine();
    }
}
