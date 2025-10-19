package calculator.utils;

import calculator.common.Body;
import calculator.common.ErrorMessage;
import calculator.model.Delimiters;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class NumbersParser {

    private NumbersParser() {
    }

    public static List<BigDecimal> parse(final Body body, final Delimiters delims) {
        if (body.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.NON_BLANK_SPACE.getMessage());
        }
        final String raw = body.value();

        final String text = raw.trim();
        if (text.isBlank()) {
            return List.of(BigDecimal.ZERO);
        }

        final Set<String> delimiterTokens = delims.getTokens();
        final String regex = delims.getRegex();

        ValidatorUtil.validateSpaceUsage(text, delimiterTokens);

        final String[] tokens = regex.isEmpty() ? new String[]{text} : text.split(regex, -1);

        final boolean dotIsDelimiter = delimiterTokens.contains(".");

        final List<BigDecimal> result = new ArrayList<>();
        for (String token : tokens) {
            if (token == null || token.isBlank()) {
                continue;
            }

            ValidatorUtil.validateNumeric(token, dotIsDelimiter);
            result.add(new BigDecimal(token));
        }

        return result.isEmpty() ? List.of(BigDecimal.ZERO) : List.copyOf(result);

    }
}