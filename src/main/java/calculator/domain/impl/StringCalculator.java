package calculator.domain.impl;

import calculator.domain.Calculator;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * {@link Calculator} 인터페이스의 표준 구현체.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.20
 */
public class StringCalculator implements Calculator {
    private static final String DEFAULT_DELIMITERS = ",|:";
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\\\\n(.*)");
    private static final Pattern VALID_DEFAULT_INPUT_PATTERN = Pattern.compile("^[0-9,:]*$");

    /**
     * {@inheritDoc}
     * <p>
     * 쉼표(,), 콜론(:), 또는 커스텀 구분자를 사용하여 분리한 숫자들의 합을 계산합니다.
     */
    @Override
    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        String[] numberStrings = split(text);
        int[] numbers = parseAndValidate(numberStrings);
        return sum(numbers);
    }

    private String[] split(String text) {
        Matcher m = CUSTOM_DELIMITER_PATTERN.matcher(text);
        if (m.find()) {
            String customDelimiter = m.group(1);
            String numbersText = m.group(2);
            String effectiveDelimiters = Pattern.quote(customDelimiter) + "|" + DEFAULT_DELIMITERS;
            return numbersText.split(effectiveDelimiters);
        }
        if (!VALID_DEFAULT_INPUT_PATTERN.matcher(text).matches()) {
            throw new IllegalArgumentException("기본 구분자(쉼표, 콜론)와 숫자 외의 문자는 사용할 수 없습니다. 커스텀 구분자를 사용해 주세요.");
        }
        return text.split(DEFAULT_DELIMITERS);
    }

    private int[] parseAndValidate(String[] numberStrings) {
        int[] numbers = Arrays.stream(numberStrings)
                .mapToInt(Integer::parseInt)
                .toArray();

        List<Integer> negativeNumbers = Arrays.stream(numbers)
                .filter(n -> n < 0)
                .boxed()
                .collect(Collectors.toList());

        if (!negativeNumbers.isEmpty()) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + negativeNumbers);
        }
        return numbers;
    }

    /**
     * 숫자 배열의 총합을 구한다.
     *
     * @param numbers 합산할 숫자 배열
     * @return 숫자들의 총합
     */
    private int sum(int[] numbers) {
        return Arrays.stream(numbers).sum();
    }
}