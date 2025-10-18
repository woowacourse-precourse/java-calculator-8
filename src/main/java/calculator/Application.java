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

        str = addCustomDelimiter(str, delimiters);
        int result = handleAddition(str, delimiters);
        System.out.println("결과 : " + result);
    }

    private static String addCustomDelimiter(String str, List<String> delimiters) {
        if (str.startsWith("//")) {
            int newLineIndex = str.indexOf("\\n");
            if (newLineIndex != 3) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
            }
            String customDelimiter = str.substring(2, 3);
            delimiters.add(customDelimiter);
            str = str.substring(newLineIndex + 2);
        }
        return str;
    }

    private static int handleAddition(String str, List<String> delimiters) {
        int result = 0, buffer = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                buffer *= 10;
                buffer += str.charAt(i) - '0';
            } else {
                if (!delimiters.contains(str.substring(i, i + 1))) {
                    throw new IllegalArgumentException("잘못된 구분자를 입력하였습니다.");
                }
                result += buffer;
                buffer = 0;
            }
        }
        result += buffer;
        return result;
    }
}
