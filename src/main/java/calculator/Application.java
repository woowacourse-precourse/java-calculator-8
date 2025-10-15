package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class Application {
    public static final List<String> DEFAULT_DELIMITER = List.of(",", ":");

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = Console.readLine();

        List<String> delimiters = new ArrayList<>(DEFAULT_DELIMITER);

        addCustomDelimiter(str, delimiters);
    }

    private static void addCustomDelimiter(String str, List<String> delimiters) {
        if (str.startsWith("//")) {
            int newLineIndex = str.indexOf("\\n");
            if (newLineIndex < 3) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
            }
            String customDelimiter = str.substring(2, newLineIndex);
            delimiters.add(customDelimiter);
        }
    }
}
