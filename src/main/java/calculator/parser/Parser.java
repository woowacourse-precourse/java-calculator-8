package calculator.parser;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 문자열을 기준에 따라 파싱한다.
 * */
public class Parser {

    private Parser() {}


    /**
     * 구분자에 따라 숫자를 파싱한다.
     *
     * @param input 문자열
     * @return 파싱된 숫자 배열
     * */
    public static int[] parse(String input) {
        if (input == null || input.isEmpty()) {
            return new int[]{0};
        }

        String delimiter = ",|:";

        Pattern pattern = Pattern.compile("//(.*?)\\n");
        Matcher matcher = pattern.matcher(input);
        if (matcher.find()) {
            delimiter += '|' + matcher.group(1);
            input = input.substring(matcher.end());
        }

        String[] numbers = input.split(delimiter);

        int[] result = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            String number = numbers[i].trim();
            if (number.isEmpty()) {
                throw new IllegalArgumentException("빈 문자열이 포함되었습니다.");
            }
            try {
                result[i] = Integer.parseInt(number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("잘못된 숫자가 입력되었습니다: " + number);
            }

            if (result[i] < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + result[i]);
            }
        }

        return result;
    }

}
