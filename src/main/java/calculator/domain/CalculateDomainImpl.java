package calculator.domain;

import calculator.exception.InvalidInputException;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculateDomainImpl implements CalculateDomain {

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.*?)\\r?\\n(.*)");
    private static final Pattern DEFAULT_SPLIT = Pattern.compile("[,:]");

    /**
     * 입력된 문자열을 파싱하여 구분자 기준으로 숫자를 분리하고 합산합니다.
     *
     * @param text 구분자와 숫자 문자열
     * @return 숫자의 총합
     * @throws InvalidInputException 입력 형식이 잘못되거나 음수가 포함된 경우
     */
    @Override
    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        String normalized = text.replace("\\n", "\n");

        String[] tokens;
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(normalized);

        if (matcher.matches()) {
            String custom = matcher.group(1);
            String body = matcher.group(2);

            if (custom.length() != 1) {
                throw new InvalidInputException("커스텀 구분자는 단일 문자여야 합니다: " + custom);
            }
            if (body.isEmpty()) {
                throw new InvalidInputException("숫자 목록이 비어 있습니다");
            }

            tokens = body.split(Pattern.quote(custom), -1);
        } else {
            tokens = DEFAULT_SPLIT.split(normalized, -1);
        }

        for (String t : tokens) {
            if (t == null || t.trim().isEmpty()) {
                throw new InvalidInputException("빈 값은 허용되지 않습니다");
            }
        }

        int[] numbers;
        try {
            numbers = Arrays.stream(tokens)
                    .map(String::trim)
                    .mapToInt(Integer::parseInt)
                    .toArray();
        } catch (NumberFormatException e) {
            throw new InvalidInputException("입력 문자열에 숫자가 아닌 값이 포함되어 있습니다", e);
        }

        List<Integer> nonPositives = Arrays.stream(numbers)
                .filter(n -> n < 0)
                .boxed()
                .toList();

        if (!nonPositives.isEmpty()) {
            throw new InvalidInputException("양수만 허용됩니다: " + nonPositives);
        }

        return Arrays.stream(numbers).sum();
    }
}