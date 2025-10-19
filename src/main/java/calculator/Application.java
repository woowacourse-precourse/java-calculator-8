package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        String numberString;
        String delimiter;

        if (input.startsWith("//")) {
            input = input.replace("\\n", "\n");
            int end = input.indexOf('\n');
            if (end == -1) {
                throw new IllegalArgumentException("[C3] 커스텀 구분자를 올바르게 입력해주세요. (//와 \\n 사이)");
            }
            delimiter = input.substring(2, end);
            validDelimiter(delimiter);
            delimiter = Pattern.quote(delimiter);
            numberString = input.substring(end + 1);

        } else {
            numberString = input;
            delimiter = ",|:";
        }
        if (isEmpty(numberString)) {
            System.out.println("결과 : " + 0);
            return;
        }
        String[] numbers = numberString.split(delimiter);

        int result = 0;
        for (String s : numbers) {
            int number = Integer.parseInt(s);
            if (number <= 0) {
                throw new IllegalArgumentException("[C4] 숫자는 양수만 입력할 수 있습니다.");
            }
            result += number;
        }
        System.out.println("구분자: " + delimiter);
        System.out.println("숫자 부분: " + numberString);
        System.out.println("숫자들: " + Arrays.toString(numbers));

        System.out.println("결과 : " + result);
    }

    private static boolean isEmpty(String input) {
        if (input.length() == 0) {
            return true;
        }
        return false;
    }

    private static void validDelimiter(String delimiter) {
        if (delimiter.matches(".*\\d.*")) {
            throw new IllegalArgumentException("[C1] 숫자는 커스텀 구분자로 등록할 수 없습니다.");
        }
    }
}
