package calculator.domain;

import static calculator.domain.constant.SeparatorRule.CUSTOM_SEPARATOR_END;
import static calculator.domain.constant.SeparatorRule.CUSTOM_SEPARATOR_START;
import static calculator.domain.constant.SeparatorRule.DEFAULT_SEPARATORS;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * 문자열 기반 덧셈 계산을 수행하는 도메인 클래스.
 * <p>
 * 입력 문자열에서 숫자와 구분자를 파싱하여 합계를 계산합니다.
 * <p>
 * 기본 구분자는 쉼표(,)와 콜론(:)이며, {@code //커스텀구분자\n} 형식으로 커스텀 구분자를 지정할 수 있습니다.
 * </p>
 *
 * <p>예시:</p>
 * <pre>
 * "1,2,3"       → 6
 * "//;\n1;2;3"  → 6
 * </pre>
 *
 * <p>예외 상황:</p>
 * <ul>
 *   <li>커스텀 구분자 선언 형식이 잘못된 경우 {@link IllegalArgumentException}</li>
 *   <li>음수가 포함된 경우 {@link IllegalArgumentException}</li>
 *   <li>숫자 형식이 잘못된 경우 {@link IllegalArgumentException}</li>
 * </ul>
 */
public class StringCalculator {

    /**
     * 문자열 덧셈을 수행합니다.
     *
     * @param userInput 사용자 입력 문자열
     * @return 모든 숫자의 합. 입력이 null이거나 비어 있으면 0을 반환
     * @throws IllegalArgumentException 커스텀 구분자 형식 오류, 음수 포함, 숫자 형식 오류 발생 시
     */
    public long calculateSum(String userInput) {
        if (userInput == null || userInput.isBlank()) {
            return 0L;
        }

        Set<String> separators = new HashSet<>(DEFAULT_SEPARATORS);
        ParsedSeparator result = extractSeparators(userInput);
        result.customSeparator().ifPresent(separators::add);

        List<String> tokens = splitBySeparators(result.remaining(), separators);
        List<Integer> numbers = parseNumbers(tokens);

        return numbers.stream()
                .mapToLong(Integer::longValue)
                .sum();
    }

    /**
     * 커스텀 구분자가 선언되어 있는지 검사하고, 존재할 경우 이를 추출합니다.
     *
     * @param userInput 사용자 입력 문자열
     * @return 남은 본문 문자열과 커스텀 구분자(Optional)
     * @throws IllegalArgumentException 커스텀 구분자 선언 형식이 잘못된 경우
     */
    private ParsedSeparator extractSeparators(String userInput) {
        if (!userInput.startsWith(CUSTOM_SEPARATOR_START)) {
            return new ParsedSeparator(userInput, Optional.empty());
        }

        int endIndex = userInput.indexOf(CUSTOM_SEPARATOR_END);
        if (endIndex == -1) {
            throw new IllegalArgumentException("[Separator] 커스텀 구분자를 인식할 수 없습니다.");
        }

        String customSeparator = userInput.substring(CUSTOM_SEPARATOR_START.length(), endIndex);
        String remaining = userInput.substring(endIndex + CUSTOM_SEPARATOR_END.length());

        return new ParsedSeparator(remaining,
                customSeparator.isEmpty() ? Optional.empty() : Optional.of(customSeparator));
    }

    /**
     * 지정된 구분자들을 기준으로 입력 문자열을 분리합니다.
     *
     * @param userInput  분리 대상 문자열
     * @param separators 사용할 구분자 집합
     * @return 분리된 문자열 리스트 (빈 문자열은 제거됨)
     */
    private List<String> splitBySeparators(String userInput, Set<String> separators) {
        String regex = String.join("|", separators.stream()
                .map(Pattern::quote)
                .toList());

        return Arrays.stream(userInput.split(regex))
                .filter(s -> !s.isEmpty())
                .toList();
    }

    /**
     * 문자열 리스트를 정수 리스트로 변환합니다.
     *
     * @param tokens 숫자 문자열 리스트
     * @return 변환된 정수 리스트
     * @throws IllegalArgumentException 음수 또는 숫자 형식 오류 발생 시
     */
    private List<Integer> parseNumbers(List<String> tokens) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            if (token == null || token.isEmpty()) {
                continue;
            }
            try {
                int value = Integer.parseInt(token);
                if (value < 0) {
                    throw new IllegalArgumentException("[Input] 음수는 입력할 수 없습니다: " + token);
                }
                numbers.add(value);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[Parsing] 숫자 형식 오류: " + token, e);
            }
        }
        return numbers;
    }

    /**
     * 문자열 파싱 결과를 표현하는 불변 데이터 객체.
     *
     * @param remaining       구분자 추출 후 남은 문자열
     * @param customSeparator 커스텀 구분자 (없으면 Optional.empty)
     */
    private record ParsedSeparator(String remaining, Optional<String> customSeparator) {
    }
}