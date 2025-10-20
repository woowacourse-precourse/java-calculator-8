package calculator;

import java.util.HashSet;
import java.util.Set;

public class Formatter {
    private static final Formatter INSTANCE = new Formatter();

    public Formatted separateText(String originalText, Set<Character> defaultSeparators) {
        StringBuilder resultBuilder = new StringBuilder();
        Set<Character> separators = new HashSet<>(defaultSeparators);

        String expression = originalText;
        while (!expression.isEmpty()) {
            int start = expression.indexOf("//");   // 커스텀 구분자 시작 위치
            int end = expression.indexOf("\\n");    // 커스텀 구분자 끝 위치

            if (start == -1 || end == -1) {         //커스텀 구분자가 없는 경우
                resultBuilder.append(expression);
                break;
            } else if (end - start != 3) {          // 커스텀 구분자는 문자이므로 길이가 1이 아니면 예외를 던진다.
                throw new IllegalArgumentException("구분자의 길이가 1이 아닙니다.");
            }

            separators.add(expression.charAt(start + 2));
            resultBuilder.append(expression, 0, start);
            expression = expression.substring(end + 2);
        }

        return new Formatted(resultBuilder.toString(), separators);
    }

    public static Formatter getInstance() {
        return INSTANCE;
    }

    private Formatter() {

    }

    public static class Formatted {
        private final Set<Character> separators;
        private final String seperatedText;

        public Formatted(String seperatedText, Set<Character> separators) {
            this.seperatedText = seperatedText;
            this.separators = separators;
        }

        public String getSeperatedText() {
            return seperatedText;
        }

        public Set<Character> getSeparators() {
            return separators;
        }
    }
}
