package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// 입력 문자열을 파싱하는 클래스 (파싱 책임만 담당)
public class InputParser {
    // 커스텀 구분자 패턴: //와 \n 사이의 문자를 추출
    private static final Pattern CUSTOM = Pattern.compile("^//(.)\\\\n(.*)");
    private static final String DEFAULT = "[,:]";

    private final NumberValidator validator;

    public InputParser(NumberValidator validator) {
        this.validator = validator;
    }

    // 문자열을 구분자로 분리하여 숫자 배열로 변환
    public List<Integer> parse(String input) {
        if (input == null || input.isEmpty()) {
            return new ArrayList<>();
        }

        // Matcher를 사용해 커스텀 구분자 패턴 확인
        Matcher matcher = CUSTOM.matcher(input);

        String delimiter;
        String numbers;

        if (matcher.find()) {
            // 그룹 1: 커스텀 구분자, 그룹 2: 숫자 부분
            String customDelimiter = matcher.group(1);
            delimiter = Pattern.quote(customDelimiter);  // 특수문자 이스케이프 처리
            numbers = matcher.group(2);
        } else {
            // 기본 구분자 사용
            delimiter = DEFAULT;
            numbers = input;
        }

        return split(numbers, delimiter);
    }

    // 문자열을 구분자로 분리하고 정수로 변환
    private List<Integer> split(String numbers, String delimiter) {
        if (numbers.isEmpty()) {
            return new ArrayList<>();
        }

        // split 메서드로 구분자로 분리
        String[] tokens = numbers.split(delimiter);
        List<Integer> result = new ArrayList<>();

        for (String token : tokens) {
            int number = parseNumber(token);
            validator.validate(number);  // 검증 책임을 NumberValidator에게 위임
            result.add(number);
        }

        return result;
    }

    // 문자열을 정수로 변환
    private int parseNumber(String token) {
        try {
            return Integer.parseInt(token.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }
    }
}
