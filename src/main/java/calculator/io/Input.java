package calculator.io;

import camp.nextstep.edu.missionutils.Console;

// 입력
public class Input {

    public static int run() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String value = Console.readLine();

        if (isNullOrBlank(value)) {
            return 0;
        }

        return 1;
    }

    private static boolean isNullOrBlank(String value) {
        return value == null || value.isBlank();
    }

}
