package calculator;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Application {
    public static void main(String[] args) {
        ConsoleView consoleView = new ConsoleView();

        String readLine = consoleView.readLine();
        int result = calculate(readLine);

        consoleView.printResult(result);
    }

    public static int calculate(String input) {

        // 입력이 없을 경우 더할 숫자가 없으므로 0 반환
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 기본 구분자(쉼표, 콜론) 등록
        Set<String> delimiters = new HashSet<>(Arrays.asList(",", ":"));
        String numbers = input;

        // 커스텀 구분자를 등록
        while (numbers.startsWith("//")) {
            int pos = numbers.indexOf("\\n");
            if (pos < 0) {
                throw new IllegalArgumentException("\\n 이 없습니다. (문자 그대로 입력해야 함)");
            }

            String header = numbers.substring(2, pos);
            if (header.isEmpty()) {
                throw new IllegalArgumentException("구분자가 비어 있습니다.");
            }
            for (char c : header.toCharArray()) {
                if (Character.isDigit(c)) {
                    throw new IllegalArgumentException("숫자는 구분자로 사용할 수 없습니다: " + header);
                }
            }

            delimiters.add(header);

            numbers = numbers.substring(pos + 2);
        }

        int sum = 0;
        boolean lastWasDelimiter = true;
        StringBuilder buf = new StringBuilder();

        while (!numbers.isEmpty()) {
            String match = findMatchingDelimiter(numbers, delimiters);
            if (match != null) {

                // 연속 또는 선행 구분자 감지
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

        // 마지막이 구분자로 끝나면 예외
        if (lastWasDelimiter) {
            throw new IllegalArgumentException("후행 구분자는 허용되지 않습니다.");
        }

        sum += parsePositiveInt(buf);
        return sum;
    }

    private static String findMatchingDelimiter(String s, Set<String> delimiters) {
        for (String d : delimiters) {
            if (s.startsWith(d)) {
                return d;
            }
        }
        return null;
    }

    private static int parsePositiveInt(StringBuilder sb) {
        try {
            return Integer.parseInt(sb.toString());

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("숫자 변환 실패: " + sb);
        }
    }

}
