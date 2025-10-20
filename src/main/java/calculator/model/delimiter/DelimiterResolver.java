package calculator.model.delimiter;

import calculator.model.splitter.SplitPlan;

import static calculator.common.constant.DelimiterConstant.CUSTOM_DELIMITER_PREFIX;
import static calculator.common.constant.DelimiterConstant.CUSTOM_DELIMITER_SEPARATOR;

public class DelimiterResolver {

    public SplitPlan resolve(String input) {
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            int sep = input.indexOf(CUSTOM_DELIMITER_SEPARATOR, CUSTOM_DELIMITER_PREFIX.length());
            requireHasNewline(sep);

            String custom = input.substring(CUSTOM_DELIMITER_PREFIX.length(), sep);
            requireSingleCharDelimiter(custom);

            String numbers = input.substring(sep + CUSTOM_DELIMITER_SEPARATOR.length());
            requireNumbersNotBlank(numbers);

            return new SplitPlan(new CustomDelimiterPolicy(custom), numbers);
        }
        return new SplitPlan(DefaultDelimiterPolicy.INSTANCE, input);
    }

    public static void requireHasNewline(int sep) {
        if (sep < 0) {
            throw new IllegalArgumentException("잘못된 구분자 형식입니다.");
        }
    }

    public static void requireSingleCharDelimiter(String custom) {
        if (custom == null || custom.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
        }
        if (custom.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 1글자여야 합니다.");
        }
    }

    public static void requireNumbersNotBlank(String numbers) {
        if (numbers == null || numbers.isBlank()) {
            throw new IllegalArgumentException("숫자 본문이 비어 있습니다.");
        }
    }
}