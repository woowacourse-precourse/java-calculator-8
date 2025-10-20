package calculator.model.delimiter;

import calculator.model.splitter.SplitPlan;
import calculator.model.validation.ResolverValidator;

import static calculator.common.constant.DelimiterConstant.CUSTOM_DELIMITER_PREFIX;
import static calculator.common.constant.DelimiterConstant.CUSTOM_DELIMITER_SEPARATOR;

public class DelimiterResolver {

    public SplitPlan resolve(String input) {
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            int sep = input.indexOf(CUSTOM_DELIMITER_SEPARATOR, CUSTOM_DELIMITER_PREFIX.length());
            ResolverValidator.requireHasNewline(sep);

            String custom = input.substring(CUSTOM_DELIMITER_PREFIX.length(), sep);
            ResolverValidator.requireSingleCharDelimiter(custom);

            String numbers = input.substring(sep + CUSTOM_DELIMITER_SEPARATOR.length());
            ResolverValidator.requireNumbersNotBlank(numbers);

            return new SplitPlan(new CustomDelimiterPolicy(custom), numbers);
        }
        return new SplitPlan(DefaultDelimiterPolicy.INSTANCE, input);
    }
}