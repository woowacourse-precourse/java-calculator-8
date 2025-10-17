package calculator.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;

public class InputView {

    // 사용자의 입력값을 읽어 String으로 반환하는 정적 메서드
    public String readInput() {
        String firstLine = readLineSafely();

        // 첫 입력값이 null일 경우 ""로 반환
        if (firstLine == null) {
            return "";
        }

        if (firstLine.startsWith("//")) { // 첫 입력값이 //일 때
            String secondLine = readLineSafely(); // 2번째 입력값을 받은 후 null일때 ""반환
            if (secondLine == null) {
                secondLine = "";
            }
            return firstLine + "\n" + secondLine; // 커스텀 구분자로 입력되었을때 해당 값을 입력받음
        }

        return firstLine;
    }

    private String readLineSafely() {
        try {
            return Console.readLine();
        } catch (NoSuchElementException e) {
            return null;
        }
    }
}
