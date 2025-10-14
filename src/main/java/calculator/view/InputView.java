package calculator.view;

import static camp.nextstep.edu.missionutils.Console.readLine;

public final class InputView {

    private InputView() {
    }

    public static String getUserString() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        return readLine();
    }
}
