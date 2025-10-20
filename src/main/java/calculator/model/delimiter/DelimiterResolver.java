package calculator.model.delimiter;

import calculator.model.splitter.SplitPlan;

import static calculator.common.constant.DelimiterConstant.CUSTOM_DELIMITER_PREFIX;
import static calculator.common.constant.DelimiterConstant.CUSTOM_DELIMITER_SEPARATOR;

public class DelimiterResolver {

    private static final int SINGLE_DELIMITER_LENGTH = 1;
    private static final int NOT_FOUND = -1;

    public SplitPlan resolve(String input) {
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            int headerNewlineIndex = input.indexOf(
                    CUSTOM_DELIMITER_SEPARATOR, CUSTOM_DELIMITER_PREFIX.length());
            requireFoundSeparator(headerNewlineIndex);

            String customDelimiter = input.substring(
                    CUSTOM_DELIMITER_PREFIX.length(), headerNewlineIndex);
            requireSingleCharDelimiter(customDelimiter);

            String numberSection = input.substring(
                    headerNewlineIndex + CUSTOM_DELIMITER_SEPARATOR.length());
            requireNumbersNotBlank(numberSection);

            return new SplitPlan(new CustomDelimiterPolicy(customDelimiter), numberSection);
        }
        return new SplitPlan(DefaultDelimiterPolicy.INSTANCE, input);
    }

    public static void requireFoundSeparator(int separatorIndex) {
        if (separatorIndex == NOT_FOUND) {
            throw new IllegalArgumentException("잘못된 구분자 형식입니다.");
        }
    }

    public static void requireSingleCharDelimiter(String customDelimiter) {
        if (customDelimiter == null || customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
        }
        if (customDelimiter.length() != SINGLE_DELIMITER_LENGTH) {
            throw new IllegalArgumentException("커스텀 구분자는 1글자여야 합니다.");
        }
    }

    public static void requireNumbersNotBlank(String numberSection) {
        if (numberSection == null || numberSection.isBlank()) {
            throw new IllegalArgumentException("숫자 본문이 비어 있습니다.");
        }
    }
}