package calculator.io;

import calculator.exception.IllegalArgumentException;
import camp.nextstep.edu.missionutils.Console;

public class ConsoleInput {
    /**
     * 콘솔에서 문자열을 입력받아 반환합니다.
     *
     * @return 입력 문자열
     * @throws IllegalArgumentException 입력값이 null이거나 공백만 포함된 경우
     */
    public String readLine() {
        String input = Console.readLine();

        if (input == null) {
            throw new IllegalArgumentException("입력값이 null입니다");
        }
        if (input.trim().isEmpty() && !input.isEmpty()) {
            throw new IllegalArgumentException("입력값이 공백만 포함되어 있습니다");
        }

        return input;
    }
}
