package calculator;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 문자열 파싱 전용 유틸리티 클래스
 */
class DelimiterParser {

    // 기본 구분자
    private static final String DEFAULT_DELIMITERS = ",:";

    // 커스텀 구분자 패턴
    private static final Pattern CUSTOM_DELIMITERS_PATTERN = Pattern.compile("^//(.*?)\\\\n");

    // 유틸리티 클래스 객체 생성 및 상속 방지
    private DelimiterParser() {
        throw new AssertionError();
    }

    /**
     * line에 커스텀 구분자가 있으면 커스텀 구분자를 추출하는 메서드
     *
     * @param line
     * @return Optional로 감싼 커스텀 구분자
     */
    public static Optional<String> getCustomDelimiters(String line) {
        return Optional.of(CUSTOM_DELIMITERS_PATTERN.matcher(line))
                .filter(Matcher::find)
                .map(m -> m.group(1));
    }

    /**
     * line에 커스텀 구분자가 있으면 해당 패턴을 제거한 문자열을 추출하는 클래스
     *
     * @param line
     * @return 패턴 부분을 제거한 line
     */
    public static String removeCustomDelimiterPattern(String line) {
        return line.replaceFirst(CUSTOM_DELIMITERS_PATTERN.pattern(), "");
    }

    /**
     * line에 구분자를 적용하여 분리된 숫자를 추출하는 메서드
     * 커스텀 구분자가 있으면 커스텀 구분자 패턴 뒷부분부터 구분자를 적용하여 파싱
     * 커스텀 구분자가 없으면 기본 구분자를 적용하여 파싱
     *
     * @param line
     * @return 추출한 숫자로 이루어진 List
     */
    public static List<BigInteger> parse(String line) {
        return getCustomDelimiters(line)
                .map(d -> {
                    if (d.isEmpty()) throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
                    return parseWithDelimiter(removeCustomDelimiterPattern(line), d);
                })
                .orElseGet(() -> parseWithDelimiter(line, DEFAULT_DELIMITERS));
    }

    /**
     * line에 구분자를 적용하여 분리된 숫자를 추출하는 메서드
     *
     * @param line
     * @param delimiter
     * @return 추출한 숫자로 이루어진 List
     */
    private static List<BigInteger> parseWithDelimiter(String line, String delimiter) {
        return Arrays.stream(line.split("[" + delimiter + "]", -1))
                .filter(s -> !s.isEmpty())
                .map(DelimiterParser::convertToBigInteger)
                .toList();
    }

    /**
     * 주어진 문자열을 BigInteger로 변환하는 메서드
     *
     * @param number
     * @return 변환된 숫자
     */
    private static BigInteger convertToBigInteger(String number) {
        BigInteger bigInteger = validate(number);

        if (bigInteger.signum() <= 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }

        return bigInteger;
    }

    /**
     * String -> BigInteger 변환이 가능한지 체크하고 변환하는 메서드
     *
     * @param number
     * @return 변환된 숫자
     */
    private static BigInteger validate(String number) {
        try {
            return new BigInteger(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 입력값입니다.");
        }
    }
}
