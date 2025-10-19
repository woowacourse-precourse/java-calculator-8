package exception;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CheckError {
    public static boolean checkError(String input) {

        //공백 & 기본 구분자 케이스 검증
        if (input.isEmpty() || input.matches("^[1-9][0-9]*([,:][1-9][0-9]*)*$")) {
            return true;
        }

        //커스텀 구분자 케이스에 대한 검증
        Pattern pattern = Pattern.compile("^//([^0-9])\\\\n");
        Matcher matcher = pattern.matcher(input);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            String[] parts = input.split("\\\\n", 2);
            String numbers = parts[1];

            //구분자 지정 이후 문자열이 비어있는 경우 통과
            if (numbers.isEmpty()) {
                return false;
            }

            //구분자 지정 이후 형식이 잘못된 경우 예외 발생
            String numberPattern = "^[1-9][0-9]*(" + Pattern.quote(customDelimiter) + "[1-9][0-9]*)*$";
            if (!numbers.matches(numberPattern)) {
                throw new IllegalArgumentException();
            }

            //형식 이상없을 경우 통과
            return false;
        }

        throw new IllegalArgumentException();
    }

}
