package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public abstract class InputView {
    public static String input() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        if (input == null) {
            throw new IllegalArgumentException("[ERROR] 입력 값이 null 입니다.");
        }
        return input;
    }
}
