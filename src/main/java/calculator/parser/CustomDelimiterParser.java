package calculator.parser;

import calculator.validator.DelimiterValidator;

import java.util.Arrays;

/**
 *  커스텀 구분자를 기분으로 정수 배열을 반환
 */
public class CustomDelimiterParser implements Parser{

    private final DelimiterValidator validator = new DelimiterValidator();


    @Override
    public int[] parse(String input) {
        validator.validateCustomDelimiterFormat(input);

        String[] parts = input.split("\n", 2);
        String delimiter = parts[0].substring(2); //구분자 추출
        String numberPart = parts.length > 1 ? parts[1] : "";

        if (numberPart.isEmpty()) {
            return new int[]{0}; // 빈 문자열 처리
        }

        return Arrays.stream(numberPart.split(delimiter))
                .mapToInt(Integer::parseInt)
                .toArray();
    }

}
