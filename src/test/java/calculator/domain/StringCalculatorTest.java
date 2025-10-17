package calculator.domain;

import static calculator.domain.constant.SeparatorRule.CUSTOM_SEPARATOR_END;
import static calculator.domain.constant.SeparatorRule.CUSTOM_SEPARATOR_START;
import static calculator.domain.constant.SeparatorRule.DEFAULT_SEPARATORS;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.params.provider.Arguments.of;
import static util.RandomUtil.randomString;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("StringCalculator 테스트")
class StringCalculatorTest {

    private final StringCalculator calculator = new StringCalculator();

    // --- 기본 구분자 & 커스텀 구분자 식별 토큰 ---
    private static final String FIRST_SEPARATOR;
    private static final String SECOND_SEPARATOR;
    private static final String START_TOKEN = CUSTOM_SEPARATOR_START;
    private static final String END_TOKEN = CUSTOM_SEPARATOR_END;

    static {
        Iterator<String> iterator = DEFAULT_SEPARATORS.iterator();
        if (!iterator.hasNext()) {
            throw new IllegalStateException("DEFAULT_SEPARATORS가 비어 있습니다.");
        }
        FIRST_SEPARATOR = iterator.next();
        SECOND_SEPARATOR = iterator.hasNext() ? iterator.next() : FIRST_SEPARATOR;
    }

    // --- 커스텀 구분자 후보 ---
    private static final List<String> SPECIAL_CHARS = List.of(
            ".", "*", "|", "+", "?", "(", ")", "[", "]", "{", "}", "^", "$", "\\", START_TOKEN
    );

    private static final String RANDOM_SEPARATOR = generateRandomSeparator();

    private static String generateRandomSeparator() {
        for (int i = 0; i < 10; i++) {
            String candidate = randomString(5);
            if (!DEFAULT_SEPARATORS.contains(candidate)) {
                return candidate;
            }
        }
        throw new IllegalStateException("랜덤 구분자 생성 실패");
    }

    private static final List<String> CUSTOM_SEPARATORS = Stream.concat(
            SPECIAL_CHARS.stream(),
            Stream.of(RANDOM_SEPARATOR)
    ).toList();

    // --- 헬퍼 메서드 ---
    private static String customInput(String separator, String... numbers) {
        return START_TOKEN + separator + END_TOKEN + String.join(separator, numbers);
    }

    // --- Null or Empty 입력 ---
    @ParameterizedTest(name = "{index} => input=''{0}''")
    @MethodSource
    @DisplayName("입력이 null 또는 빈 문자열이면 0을 반환한다")
    void calculateSum_nullOrEmptyInput_returnsZero(String input) {
        assertThat(calculator.calculateSum(input)).isZero();
    }

    private static Stream<Arguments> calculateSum_nullOrEmptyInput_returnsZero() {
        return Stream.of(
                of((Object) null),
                of(""),
                of(" "),
                of("  ")
        );
    }

    // --- 기본 구분자 ---
    @ParameterizedTest(name = "{index} => input=''{0}'', expected={1}")
    @MethodSource
    @DisplayName("기본 구분자를 사용한 문자열 계산")
    void calculateSum_defaultSeparators(String input, long expected) {
        assertThat(calculator.calculateSum(input)).isEqualTo(expected);
    }

    private static Stream<Arguments> calculateSum_defaultSeparators() {
        return Stream.of(
                of("1" + FIRST_SEPARATOR + "2" + FIRST_SEPARATOR + "3", 6),
                of("1" + FIRST_SEPARATOR + "2" + SECOND_SEPARATOR + "3", 6),
                of("1" + FIRST_SEPARATOR + "2" + FIRST_SEPARATOR + "3" + FIRST_SEPARATOR + "4", 10),
                of("1" + FIRST_SEPARATOR + "2" + SECOND_SEPARATOR + "3" + FIRST_SEPARATOR + "4", 10)
        );
    }

    // --- 커스텀 구분자 ---
    @ParameterizedTest(name = "{index} => input=''{0}'', expected={1}")
    @MethodSource
    @DisplayName("커스텀 구분자를 사용한 문자열 계산")
    void calculateSum_customSeparator(String input, long expected) {
        assertThat(calculator.calculateSum(input)).isEqualTo(expected);
    }

    private static Stream<Arguments> calculateSum_customSeparator() {
        return CUSTOM_SEPARATORS.stream()
                .map(separator -> of(customInput(separator, "1", "2", "3"), 6));
    }

    // --- 음수 예외 ---
    @ParameterizedTest(name = "{index} => input=''{0}''")
    @MethodSource
    @DisplayName("음수가 포함된 문자열이면 IllegalArgumentException 발생")
    void calculateSum_negativeNumber_throwsException(String input) {
        assertThatThrownBy(() -> calculator.calculateSum(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수");
    }

    private static Stream<Arguments> calculateSum_negativeNumber_throwsException() {
        return Stream.of(
                of("-1" + FIRST_SEPARATOR + "2" + FIRST_SEPARATOR + "3"),
                of("1" + FIRST_SEPARATOR + "-2" + FIRST_SEPARATOR + "3"),
                of("1" + FIRST_SEPARATOR + "2" + FIRST_SEPARATOR + "-3")
        );
    }

    // --- 숫자 형식 예외 ---
    @ParameterizedTest(name = "{index} => input=''{0}''")
    @MethodSource
    @DisplayName("숫자 형식이 잘못되면 IllegalArgumentException 발생")
    void calculateSum_invalidNumberFormat_throwsException(String input) {
        assertThatThrownBy(() -> calculator.calculateSum(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 형식");
    }

    private static Stream<Arguments> calculateSum_invalidNumberFormat_throwsException() {
        return Stream.of(
                of("abc" + FIRST_SEPARATOR + "2" + FIRST_SEPARATOR + "3"),
                of("abc1" + FIRST_SEPARATOR + "2" + FIRST_SEPARATOR + "3"),
                of("1" + FIRST_SEPARATOR + "2abc" + FIRST_SEPARATOR + "3")
        );
    }

    // --- 빈 토큰 무시 ---
    @ParameterizedTest(name = "{index} => input=''{0}'', expected={1}")
    @MethodSource
    @DisplayName("빈 토큰은 무시하고 합산한다")
    void calculateSum_emptyTokensIgnored(String input, long expected) {
        assertThat(calculator.calculateSum(input)).isEqualTo(expected);
    }

    private static Stream<Arguments> calculateSum_emptyTokensIgnored() {
        return Stream.of(
                of(FIRST_SEPARATOR + "1" + FIRST_SEPARATOR + "2" + FIRST_SEPARATOR + "3", 6),
                of("1" + FIRST_SEPARATOR + "2" + FIRST_SEPARATOR + "3" + FIRST_SEPARATOR, 6),
                of("1" + FIRST_SEPARATOR + FIRST_SEPARATOR + "2" + FIRST_SEPARATOR + "3", 6),
                of(customInput(";", ";1", "2", "3"), 6),
                of(customInput(";", "1", ";2", "3"), 6),
                of(customInput(";", "1", "2", "3;"), 6)
        );
    }

    // --- 여러 구분자 혼합 ---
    @ParameterizedTest(name = "{index} => input=''{0}'', expected={1}")
    @MethodSource
    @DisplayName("여러 구분자가 섞인 경우에도 합산한다")
    void calculateSum_multipleSeparators(String input, long expected) {
        assertThat(calculator.calculateSum(input)).isEqualTo(expected);
    }

    private static Stream<Arguments> calculateSum_multipleSeparators() {
        return Stream.of(
                of(customInput(";") + "1" + FIRST_SEPARATOR + "2", 3),
                of(customInput(";", "1", "2") + FIRST_SEPARATOR + "3", 6),
                of(customInput(";", "1", "2") + FIRST_SEPARATOR + "3", 6)
        );
    }
}