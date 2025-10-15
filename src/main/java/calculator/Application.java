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
                throw new IllegalArgumentException("커스텀 구분자 형식에 맞지 않습니다.");
            }
            delimiter = input.substring(2, end);
            delimiter = Pattern.quote(delimiter);
            numberString = input.substring(end + 1);

        } else {
            numberString = input;
            delimiter = ",|:";
        }
        String[] numbers = numberString.split(delimiter);

        int result = 0;
        for (String s : numbers) {
            int number = Integer.parseInt(s);
            result += number;
        }
        System.out.println("구분자: " + delimiter);
        System.out.println("숫자 부분: " + numberString);
        System.out.println("숫자들: " + Arrays.toString(numbers));

        System.out.println("결과 : " + result);
    }
}
