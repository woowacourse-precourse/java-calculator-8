package calculator.domain;

import calculator.exception.IllegalArgumentException;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculateDomainImpl implements CalculateDomain {

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\r?\n(.*)");
    private static final String DEFAULT_DELIMITERS_REGEX = "[,:]";

    /**
     * 문자열을 입력받아 덧셈 결과를 반환합니다.
     * 모든 파싱, 검증, 합산 로직이 이 메서드 내에 포함됩니다.
     *
     * @param text 덧셈할 문자열
     * @return 덧셈 결과
     * @throws IllegalArgumentException 숫자가 아닌 값, 음수가 포함된 경우
     */
    @Override
    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        // 이 라인은 사실 커스텀 구분자 로직에서만 의미가 있으나,
        // 기본 구분자 로직에 영향을 주지 않으므로 그냥 두어도 괜찮습니다.
        String normalized = text.replace("\\n", "\n");

        String[] tokens;
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(normalized);

        if (matcher.matches()) {
            String custom = matcher.group(1);
            String body = matcher.group(2);

            // (참고) 정규식이 (.)이므로 custom.length() != 1 검사는
            // 사실상 필요 없지만, 명시적으로 두는 것도 좋습니다.
            if (custom.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 단일 문자여야 합니다: " + custom);
            }
            if (body.isEmpty()) {
                // 커스텀 구분자 뒤에 숫자가 없는 경우 (예: "//;\n")
                // 0을 반환할지 예외를 던질지는 요구사항 해석에 따라 다릅니다.
                // 만약 "숫자 목록이 비어 있습니다" 예외가 맞다면 이 코드는 정답입니다.
                // 만약 0을 반환해야 한다면 return 0; 으로 바꿔야 합니다.
                // 지금은 예외 처리가 맞는 것으로 가정합니다.
                throw new IllegalArgumentException("숫자 목록이 비어 있습니다");
            }

            tokens = body.split(Pattern.quote(custom), -1);
        } else {
            tokens = DEFAULT_DELIMITERS_REGEX.split(normalized, -1);
        }

        // [!!!] 문제의 "빈 값" 검사 for 루프를 여기서 삭제했습니다. [!!!]

        int[] numbers;
        try {
            numbers = Arrays.stream(tokens)
                    .map(String::trim)
                    // 빈 문자열 "" 이 들어오면 여기서 NumberFormatException이 발생합니다.
                    .mapToInt(Integer::parseInt)
                    .toArray();
        } catch (NumberFormatException e) {
            // "1,,2" 같은 입력이 여기서 올바르게 처리됩니다.
            throw new IllegalArgumentException("입력 문자열에 숫자가 아닌 값이 포함되어 있습니다", e);
        }

        List<Integer> nonPositives = Arrays.stream(numbers)
                .filter(n -> n < 0)
                .boxed()
                .toList();

        if (!nonPositives.isEmpty()) {
            // 요구사항에 "음수"를 입력할 경우 IllegalArgumentException을 발생시키라고 되어 있습니다.
            // InvalidInputException이 IllegalArgumentException의 하위 클래스라면 괜찮습니다.
            throw new IllegalArgumentException("양수만 허용됩니다: " + nonPositives);
        }

        return Arrays.stream(numbers).sum();
    }
}