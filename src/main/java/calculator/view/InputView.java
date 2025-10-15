package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public String inputString() {
        String line = Console.readLine();
        if (line.isBlank()) {
            throw new IllegalArgumentException("빈값은 허용되지 않습니다.");
        }
        return line;
    }
}
