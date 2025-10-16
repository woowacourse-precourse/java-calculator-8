package calculator.domain;

import java.util.StringTokenizer;

public class Delimiter {
    private final String value;

    public Delimiter(String value) {
        this.value = value;
    }

    public static Delimiter from(String input) {
        String extractDelimiter = Delimiter.extractDelimiter(input);
        return new Delimiter(extractDelimiter);
    }

    public static String extractDelimiter(String input) {
        //  커스텀 구분자 추출 ("//"와 "\n" 사이) 없으면 기본 구분자
        if (input.contains("//")) {
            int startIndex = input.indexOf("//") + 2;
            int endIndex = input.indexOf("\\n");

            if (endIndex == -1) {
                throw new IllegalArgumentException("잘못된 형식입니다.");
            }

            String customDelimiter = input.substring(startIndex, endIndex);
            return customDelimiter + ",|:";
        }

        return ",|:";
    }

    public int[] splitByDelimiter(String numbers) {
        // 구분자로 문자열 분리
        StringTokenizer st = new StringTokenizer(numbers, value);
        int[] tokens = new int[st.countTokens()];

        int index = 0;
        while (st.hasMoreTokens()) {
            String token = st.nextToken();
            try {
                int num = Integer.parseInt(token);
                if (num < 0) {
                    throw new IllegalArgumentException("음수값이 들어왔습니다.");
                }
                tokens[index++] = num;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다." + e);
            }
        }

        return tokens;
    }
}
