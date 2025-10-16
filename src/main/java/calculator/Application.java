package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String input = readLine();

        String delimiter = parseDelimiter(input);
    }

    // 구분자 확인
    private static String parseDelimiter(String str) {
        Pattern pattern = Pattern.compile("^//(.*)\\\\n");
        Matcher matcher = pattern.matcher(str);

        String delimiter = ",;";
        if (matcher.find()) {
            delimiter = matcher.group(1);
        }

        return delimiter;
    }

    // 숫자 분리
    private static int[] parseOperand(String str, String delimiter) {
        return new int[0];
    }

    // 값 유효성 확인
    private static int[] checkValidation(int[] arr) {
        return new int[0];
    }

    // 계산
    private static int calculate(int[] arr) {
        return 0;
    }
}
