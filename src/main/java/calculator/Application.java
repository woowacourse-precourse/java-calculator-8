package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String input = readLine();

        String[] operands = parseOperands(input);
        System.out.println(Arrays.toString(operands));
    }

    // 구분자 추출 및 피연산자 분리
    private static String[] parseOperands(String str) {
        Pattern pattern = Pattern.compile("^//(.*)\\\\n");
        Matcher matcher = pattern.matcher(str);

        String DELIMITER_END = "\\n";
        String delimiter = ",|;";
        String calculateString = str;
        if (matcher.find()) {
            delimiter = matcher.group(1);

            int delimiterEndIndex = str.indexOf(DELIMITER_END);
            calculateString = str.substring(delimiterEndIndex + DELIMITER_END.length());
        }

        String[] operands = calculateString.split(delimiter);
        return operands;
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
