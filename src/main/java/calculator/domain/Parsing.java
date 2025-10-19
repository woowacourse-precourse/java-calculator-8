package calculator.domain;

import java.util.Collections;
import java.util.List;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * InputView에서 넘어온 문자열을 파싱 후, 숫자의 형식으로 보내주는 클래스입니다.
 * 입력 받은 문자열의 유효한 패턴과, 넘겨 줄 숫자의 유효한 패턴을 기반으로 수행됩니다.
 */
public class Parsing {
    private final String input;

    /**
     * 커스텀 구분자가 존재하는 문자열의 정규식 패턴입니다.
     * group(1)을 통해 커스텀 구분자를, group(2)를 통해 실변환될 문자열의 정보를 얻습니다.
     */
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.*?)\n(.*)");
    /**
     * 정수, 소수의 유효한 정규식 패턴입니다.
     * 음수 부호를 포함한 정수 및 소수의 패턴을 통해, 분할된 문자열들의 유효성 검사에 사용합니다.
     */
    private static final Pattern STANDARD_NUMBER_PATTERN = Pattern.compile(
            "(-?"
                    + "(?:[1-9][0-9]*|0)"
                    + "(?:\\.[0-9]+)?"
                    + ")"
    );

    /**
     * 파싱에 필요한 준비물을 담는 클래스입니다.
     * 파싱할 문자열, 구분자를 멤버 변수로 이용합니다.
     */
    private static class ParsingComponents {
        final String stringToBeConverted;
        final String delimiterRegex;

        ParsingComponents(String stringToBeConverted, String delimiterRegex) {
            this.stringToBeConverted = stringToBeConverted;
            this.delimiterRegex = delimiterRegex;
        }
    }

    /**
     * 입력 받은 문자열을 멤버 변수로 초기화합니다.
     *
     * @param input InputView에서 건내준 문자열로 특수한 경우에 ""으로 넘어옵니다.
     */
    public Parsing(String input) {
        this.input = input;
    }

    /**
     * 파싱의 전체 흐름을 제어합니다.
     * input의 특수 케이스 검사, 파싱 준비, 파싱, 파싱 결과물 반환순으로 진행됩니다.
     *
     * @return 유효한 숫자들의 리스트를 Numbers 클래스의 형태로 반환합니다.
     * @throws IllegalArgumentException 구분자, 음수부호, 소수점 사용 오류가 존재한다고 판단되면 발생합니다.
     */
    public Numbers parsingString() {
        if (input == null || input.isEmpty()) {
            return new Numbers(Collections.emptyList());
        }

        ParsingComponents components = prepareComponents();

        String[] splitString = components.stringToBeConverted.split(components.delimiterRegex, -1);
        List<Double> numbers = validateAndConvertToNumbers(splitString);
        return new Numbers(numbers);
    }

    /**
     * 파싱 후의 분할된 문자열들의 유효성을 판단하고, 숫자 형식으로 포맷팅합니다.
     * 빈 문자열, 올바르지 않은 숫자의 형태를 검사합니다.
     * 빈 문자열을 제외한 나머지 문자열을 유효한 숫자(정수, 소수)패턴을 통해 검사합니다.
     *
     * @param splitString 구분자를 기준으로 분할된 문자열을 입력받습니다.
     * @return 최종 유효성 검사까지 마무리된 개별 숫자들이 리스트의 형태로 반환됩니다.
     * @throws IllegalArgumentException 빈 문자열, 유효하지 않은 숫자 패턴이 존재한다고 판단되면 발생합니다.
     */
    private List<Double> validateAndConvertToNumbers(String[] splitString) {
        if (Arrays.stream(splitString).anyMatch(String::isEmpty)) {
            throw new IllegalArgumentException("구분자는 연속으로 불가");
        }
        if (!(Arrays.stream(splitString)
                .allMatch(string -> STANDARD_NUMBER_PATTERN
                        .matcher(string)
                        .matches()))) {
            throw new IllegalArgumentException("음수부호/소수점 사용 오류 or 구분자 정의 X");
        }

        return Arrays.stream(splitString)
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    /**
     * 파싱에 필요한 준비물들은 준비하는 과정을 제어합니다.
     * 상수로 정의해둔 커스텀 구분자가 포함된 문자열의 형태와 통일시키기 위해, 전처리 과정을 선행합니다.
     * 커스텀 구분자의 유무를 기준으로, 준비물을 두 가지 방법으로 준비합니다.
     *
     * @return 커스텀 구분자 유무에 따라 설정된 ParsingComponents 객체를 반환합니다.
     * @throws IllegalArgumentException 커스텀 구분자의 패턴이 유효하지 않다고 판단되면 발생합니다.
     */
    private ParsingComponents prepareComponents() {
        String processedInput = input.replace("\\n", "\n");
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(processedInput);

        if (!matcher.find()) {
            return createDefaultComponents();
        }

        return createCustomComponents(matcher);
    }

    /**
     * 커스텀 구분자 패턴의 유효성을 검사합니다.
     *
     * @param customDelimiter 검사할 커스텀 구분자의 형식을 입력받습니다.
     * @throws IllegalArgumentException 커스텀 구분자의 패턴이 유효하지 않다고 판단되면 발생합니다.
     */
    private void validateCustomDelimiter(String customDelimiter) {
        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("구분자 시그니처 속 문자필요");
        }
        if (customDelimiter.length() >= 2) {
            throw new IllegalArgumentException("구분자는 하나");
        }
        if (Character.isDigit(customDelimiter.charAt(0))) {
            throw new IllegalArgumentException("구분자는 문자만");
        }
    }

    /**
     * 커스텀 구분자가 없는 경우, 준비물을 준비합니다.
     * 기본 구분자의 패턴만을 넘겨줍니다.
     *
     * @return ParsingComponents() 파싱의 대상 문자열과 기본 구분자 패턴을 넘겨줍니다.
     */
    private ParsingComponents createDefaultComponents() {
        String delimiterRegex = "[,:]";
        return new ParsingComponents(input, delimiterRegex);
    }

    /**
     * 커스텀 구분자가 있는 경우, 준비물을 준비합니다.
     * 기본 구분자와 커스텀 구분자의 패턴을 넘겨줍니다.
     *
     * @param matcher 실변환될 문자열과 커스텀 구분자를 얻기 위해, Matcher를 입력받습니다.
     * @return ParsingComponents() 파싱의 대상 문자열과 기본 구분자 패턴을 넘겨줍니다.
     */
    private ParsingComponents createCustomComponents(Matcher matcher) {
        String customDelimiter = matcher.group(1);
        String parsableString = matcher.group(2);

        validateCustomDelimiter(customDelimiter);

        String delimiterRegex = "[,:" + customDelimiter + "]";

        return new ParsingComponents(parsableString, delimiterRegex);
    }
}