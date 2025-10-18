package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String input = readLine();
        String customDelimiter = findCustomDelimiter(input);
        input = input.replaceAll("//.*?\\\\n", "");
        String[] numbers = splitToNumbers(input, customDelimiter);

    }

    public static String[] splitToNumbers(String input, String delimiter) {
        return input.split("[,:]|" + Pattern.quote(delimiter));
    }

    public static String findCustomDelimiter(String input) {
        Matcher matcher = Pattern.compile("//(.*?)\\\\n").matcher(input);

        if (matcher.find()) {
            return matcher.group(1);
        }
        return "";
    }


}
