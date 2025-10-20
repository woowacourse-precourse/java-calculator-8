package calculator.io;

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
            return "";
        }

        return input;
    }
}
