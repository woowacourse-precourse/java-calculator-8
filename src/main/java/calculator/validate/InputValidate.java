package calculator.validate;

import java.math.BigInteger;
import java.util.regex.Pattern;

public class InputValidate {

    private static final Pattern SEPARATOR_POSSIBLE = Pattern.compile("[^a-zA-Z0-9]");

    public static void validateCustomSeparator(String separator) {
        if (separator.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 문자만 가능합니다.");
        }

        if (!SEPARATOR_POSSIBLE.matcher(separator).matches()) {
            throw new IllegalArgumentException("커스텀 구분자는 특수문자만 가능합니다.");
        }
    }

    public static BigInteger validateUserInput(String input) {
        try {
            BigInteger num = new BigInteger(input);

            if (num.compareTo(BigInteger.ZERO) < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }

            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("문자는 입력 불가능합니다.");
        }
    }

    public static void validateCustomSeparatorIndex(String userInput){
        if(userInput.contains("//") && !userInput.startsWith("//")){
            throw new IllegalArgumentException("커스텀 구분자는 반드시 문자열 맨 앞에 위치해야 합니다.");
        }
    }

    public static void isBlankUserInput(String userInput){
        if(userInput.isBlank()){
            throw new IllegalArgumentException("입력을 해주세요!");
        }
    }
}
