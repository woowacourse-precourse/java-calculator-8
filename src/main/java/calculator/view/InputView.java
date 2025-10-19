package calculator.view;

import java.util.Scanner;

public class InputView {
    private static final String INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";

    private static final Scanner SC = new Scanner(System.in);

    public String readInput() {
        System.out.println(INPUT_MESSAGE);
        if (!SC.hasNextLine()) {
            return "";
        }
        return SC.nextLine();
    }
}
