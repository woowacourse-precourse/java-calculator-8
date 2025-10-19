package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    private static final String DEFAULT_DELIMIETER = ",|:";

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        String numberString; // 숫자들(예: 1,2,3)
        String delimiter; // 구분자

        if (isDelimeter(input)) {
            int endOfDelimiter = seperateDelimeter(input);
            delimiter = extractCustomDelimeter(input, endOfDelimiter);
            validDelimiter(delimiter);
            delimiter = Pattern.quote(delimiter);
            numberString = extractNumberString(input, endOfDelimiter);
        } else {
            numberString = input;
            delimiter = DEFAULT_DELIMIETER;
        }

        if (isEmpty(numberString)) {
            System.out.println("결과 : " + 0);
            return;
        }
        String[] numbers = numberString.split(delimiter);

        validateNumber(numbers);
        int result = addAll(numbers);
        System.out.println("결과 : " + result);
    }

    private static int addAll(String[] numbers) {
        int result = 0;
        for (String s : numbers) {
            int number = Integer.parseInt(s);
            result += number;
        }
        return result;
    }

    private static void validateNumber(String[] numbers) {
        for (String s : numbers) {
            try {
                int number = Integer.parseInt(s);
                if (number <= 0) {
                    throw new IllegalArgumentException("[C4] 숫자는 양수만 입력할 수 있습니다.");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[C5] 숫자가 아닌 값이 포함되어 있습니다: " + s);
            }
        }
    }

    private static int seperateDelimeter(String input) {
        input = input.replace("\\n", "\n");
        int end = input.indexOf('\n');
        validDelimiterForm(end);
        return end;
    }

    private static String extractCustomDelimeter(String input, int endOfDelimiter) {
        return input.substring(2, endOfDelimiter);
    }

    private static String extractNumberString(String input, int endOfDelimiter) {
        return input.substring(endOfDelimiter + 2);
    }

    private static boolean isDelimeter(String input) {
        return input.startsWith("//");
    }

    private static boolean isEmpty(String input) {
        return input.isEmpty();
    }

    private static void validDelimiterForm(int endIdx) {
        if (endIdx == -1) {
            throw new IllegalArgumentException("[C3] 커스텀 구분자를 올바르게 입력해주세요. (//와 \\n 사이)");
        }
    }

    private static void validDelimiter(String delimiter) {
        if (delimiter.matches(".*\\d.*")) {
            throw new IllegalArgumentException("[C1] 숫자는 커스텀 구분자로 등록할 수 없습니다.");
        }
    }
}
