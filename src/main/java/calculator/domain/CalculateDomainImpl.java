package calculator.domain;

import calculator.exception.IllegalArgumentException;

import java.util.Arrays;
import java.util.regex.Pattern;

public class CalculateDomainImpl implements CalculateDomain {
    private static final Pattern DEFAULT_SPLIT = Pattern.compile("[,:]");

    @Override
    public int calculate(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }

        if (text.startsWith("//")) {
            int idxLiteral = text.indexOf("\\n");
            int idxReal = text.indexOf('\n');
            int sepEnd = idxLiteral >= 0 ? idxLiteral : idxReal;

            if (sepEnd != -1) {
                String custom = text.substring(2, sepEnd);
                String body = (idxLiteral >= 0)
                        ? text.substring(sepEnd + 2)
                        : text.substring(sepEnd + 1);

                String[] tokens = body.split(Pattern.quote(custom));

                return Arrays.stream(tokens).mapToInt(s -> {
                    try {
                        int n = Integer.parseInt(s);
                        if (n < 0) {
                            throw new IllegalArgumentException("양수만 입력하세요.");
                        }
                        return n;
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("숫자만 입력하세요.");
                    }
                }).sum();
            }
        }

        String[] tokens = DEFAULT_SPLIT.split(text);
        return Arrays.stream(tokens).mapToInt(s -> {
            try {
                int n = Integer.parseInt(s);
                if (n < 0) {
                    throw new IllegalArgumentException("양수만 입력하세요.");
                }
                return n;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자만 입력하세요.");
            }
        }).sum();
    }
}