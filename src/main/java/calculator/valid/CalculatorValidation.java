package calculator.valid;

import calculator.domin.Delimiter;
import calculator.exception.CalculatorException;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculatorValidation {

    // 미입력 예외 처리
    public static void checkNullInput(String input) {
        if (input == null || input.isEmpty()) {
            throw new CalculatorException("값을 입력해주세요.");
        }
    }

    // 커스텀 구분자 검사
    public static boolean checkCustomDelimiter(String input) {
        Pattern pattern = Pattern.compile("//(.*?)\\\\n(.*)");
        Matcher matcher = pattern.matcher(input);
        return matcher.find();
    }

    public static void checkIsNumber(int number) {
        if (number < 0) {
            throw new CalculatorException("음수는 허용되지 않습니다.");
        }
    }

}
