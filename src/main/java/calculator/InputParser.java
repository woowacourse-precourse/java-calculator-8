package calculator;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

    private static final List<String> DEFAULT_DELIMITERS = List.of(":", ",");
    private static final String STANDARD_DELIMITER = DEFAULT_DELIMITERS.get(0);
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    /**
     * 입력받은 문자열에서 숫자를 파싱하여 양수 리스트로 반환한다.
     * <p>입력이 비어있으면 빈 리스트를 반환한다.</p>
     *
     * @param input 사용자 입력 문자열
     * @return 문자열 내 양수 리스트 (문자열이 비어 있는 경우 빈 리스트)
     * @throws IllegalArgumentException 입력 형식이 잘못된 경우 발생
     */
    public List<Integer> parseNumbers(String input) {
        String customDelimiter = null;

        if (input.isEmpty()) {
            return List.of();
        }

        if (hasCustomDelimiter(input)) {
            customDelimiter = extractCustomDelimiter(input);
            input = removeCustomDelimiterFormat(input);
        }

        input = integrateDelimiters(input, customDelimiter);

        return convertToNumbers(input);
    }

    /**
     * 커스텀 구분자를 추출한다.
     *
     * @param input 커스텀 구분자 지정 형식을 보유한 문자열
     * @return 커스텀 구분자 (한 글자)
     * @throws IllegalArgumentException 커스텀 구분자의 길이가 1이 아닌 거나 형식이 올바르지 않은 경우 발생
     */
    private String extractCustomDelimiter(String input) {
        int start = CUSTOM_DELIMITER_PREFIX.length();
        int end = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        String customDelimiter = input.substring(start, end);

        if (customDelimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자의 형식이 올바르지 않습니다.");
        }

        return input.substring(start, end);
    }

    /**
     * 커스텀 구분자 보유 여부를 확인한다. 형식은"//<구분자>\n" 형태이다.
     *
     * @param input 사용자로부터 입력받은 문자열
     * @return 문자열의 커스텀 구분자 보유 여부
     */
    private boolean hasCustomDelimiter(String input) {
        return input.startsWith(CUSTOM_DELIMITER_PREFIX) && input.contains(CUSTOM_DELIMITER_SUFFIX);
    }

    /**
     * 기본 구분자 및 커스텀 구분자를 모두 기본 구분자 ":"로 통합한다.
     *
     * @param input           사용자로부터 입력받은 문자열
     * @param customDelimiter 커스텀 구분자 (없으면 {@code null})
     * @return 구분자가 통합된 문자열
     */
    private String integrateDelimiters(String input, String customDelimiter) {
        for (String delimiter : DEFAULT_DELIMITERS) {
            input = input.replace(delimiter, STANDARD_DELIMITER);
        }

        if (customDelimiter != null) {
            input = input.replace(customDelimiter, STANDARD_DELIMITER);
        }

        return input;
    }

    /**
     * 문자열의 숫자들의 타입을 Integer로 변환한다.
     *
     * @param input 구분자가 통합된 문자열
     * @return 변환된 숫자 리스트
     * @throws IllegalArgumentException 구분자 뒤에 숫자가 없거나, 숫자가 아닌 문자가 포함된 경우 발생
     */
    private List<Integer> convertToNumbers(String input) {
        List<Integer> numbers = new ArrayList<>();
        String[] tokens = input.split(STANDARD_DELIMITER);

        for (String token : tokens) {
            if (token.isBlank()) {
                throw new IllegalArgumentException("잘못된 입력 형식입니다.");
            }
            numbers.add(convertPositiveNumber(token));
        }

        return numbers;
    }

    /**
     * 문자열 형태의 숫자를 Integer로 변환한다.
     *
     * @param number 문자 타입 숫자
     * @return 변환된 양수
     * @throws IllegalArgumentException 숫자가 양수가 아니거나, 형식이 올바르지 않은 경우 발생
     */
    private int convertPositiveNumber(String number) {
        try {
            int convertedNumber = Integer.parseInt(number);
            if (convertedNumber < 1) {
                throw new IllegalArgumentException("입력된 수가 양수가 아닙니다.");
            }
            return convertedNumber;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("숫자 형식이 잘못되었습니다.");
        }
    }

    /**
     * 커스텀 구분자 형식을 제거한다.
     *
     * @param input 사용자로부터 입력받은 문자열
     * @return 커스텀 구분자 형식을 제거한 문자열
     */
    private String removeCustomDelimiterFormat(String input) {
        return input.substring(input.indexOf(CUSTOM_DELIMITER_SUFFIX) + CUSTOM_DELIMITER_SUFFIX.length());
    }
}
