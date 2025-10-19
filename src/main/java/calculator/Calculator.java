package calculator;

import calculator.validator.Validator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Calculator {

    // 기본 구분자
    private static final String DEFAULT_SEPARATOR = ",|:";

    // 계산기 실행
    public static int run (String input) {

        // 구분자와 숫자 영역 분리
        String separator = DEFAULT_SEPARATOR;
        String numberPart = input;

        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(input);
        if(matcher.find()) {
            separator += "|" + Pattern.quote(matcher.group(1));
            numberPart = matcher.group(2);
        }

        // 숫자 영역이 비어있다면 결과 0
        if (Validator.isEmpty(numberPart)){
            return 0;
        }

        // 입력값에 숫자 및 구분자 외 문자가 들어있는지 검증
        Validator.validateCharacter(numberPart, separator);


    }

}
