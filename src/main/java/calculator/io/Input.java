package calculator.io;

import camp.nextstep.edu.missionutils.Console;

// 입력
public class Input {

    public String readLine() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String val = Console.readLine();

        if (isNullOrBlank(val)) {
            return null;
        }

        return val;
    }

    private static boolean isNullOrBlank(String val) {
        return val == null || val.isBlank();
    }

}
