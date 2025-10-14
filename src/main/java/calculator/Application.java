package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // 1. 입력
        String input = Console.readLine();

        // 2. 입력값 처리
        String regexPattern = "^//([^\\d])\n";
        String separator = "[,:";

        Matcher matcher = Pattern.compile(regexPattern).matcher(input);
        String numbersString = input;
        if (matcher.find()) {
            separator += matcher.group(1);
            numbersString = input.substring(matcher.end());
        }
        separator += "]";

        String[] numbers = numbersString.split(separator);

    }
}
