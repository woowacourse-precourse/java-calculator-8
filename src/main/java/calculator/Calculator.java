package calculator;

import calculator.HeaderParser.Result;
import java.util.List;

public final class Calculator {

    public int sum(Result parsed) {
        DelimiterSet delimiterSet = parsed.delimiters();
        String numbers = parsed.body();

        if (numbers.isEmpty()) {
            return 0;
        }

        int sum = 0;
        boolean lastWasDelimiter = true;
        StringBuilder buf = new StringBuilder();

        List<String> delimiters = delimiterSet.byLengthDesc();

        while (!numbers.isEmpty()) {
            String match = findMatchingDelimiter(numbers, delimiters);
            if (match != null) {
                if (lastWasDelimiter) {
                    throw new IllegalArgumentException("연속/선행 구분자는 허용되지 않습니다.");
                }
                sum += parsePositiveInt(buf);
                buf.setLength(0);
                numbers = numbers.substring(match.length());
                lastWasDelimiter = true;
            } else {
                char ch = numbers.charAt(0);
                if (Character.isDigit(ch)) {
                    buf.append(ch);
                    numbers = numbers.substring(1);
                    lastWasDelimiter = false;
                } else if (ch == '-') {
                    throw new IllegalArgumentException("음수는 허용되지 않습니다.");
                } else if (Character.isWhitespace(ch)) {
                    throw new IllegalArgumentException("공백은 허용되지 않습니다.");
                } else {
                    throw new IllegalArgumentException("숫자가 아닌 문자: '" + ch + "'");
                }
            }
        }

        if (lastWasDelimiter) {
            throw new IllegalArgumentException("후행 구분자는 허용되지 않습니다.");
        }

        return sum + parsePositiveInt(buf);
    }

    private String findMatchingDelimiter(String s, List<String> delimiters) {
        for (String d : delimiters) {
            if (s.startsWith(d)) {
                return d;
            }
        }
        return null;
    }

    private int parsePositiveInt(CharSequence sb) {
        try {
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 변환 실패: " + sb);
        }
    }
}
