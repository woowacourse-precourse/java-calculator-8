package util;

import dto.CalculatorRequest;

import java.util.regex.Pattern;

public class PatternValidator {

    private static final String DEFAULT_PATTERN = "^\\d+([,:]\\d+)*$";
    private static final String CUSTOM_PATTERN = "^//(.)\\\\n\\d+(\\1\\d+)*$";



    public static void validate(CalculatorRequest calculatorRequest) {

        String input = calculatorRequest.getInput();

        if (!Pattern.matches(DEFAULT_PATTERN, input) && !Pattern.matches(CUSTOM_PATTERN, input)) {
            throw new IllegalArgumentException("입력 형식 오류입니다.");
        }
    }
}
