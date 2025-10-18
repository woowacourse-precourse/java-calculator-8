package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        System.out.println("Input String: ");
        String input = readLine();

        Delimiter.setDelimiter(input);
    }
}
