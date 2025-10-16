package calculator;

import java.util.StringTokenizer;

public class StringCalculator {
    public int calculate(String input) {
        String delimiter = extractDelimiter(input);
        String numbers = extractNumbers(input);
        int[] tokens = splitByDelimiter(numbers, delimiter);

        return sumNumbers(tokens);
    }

    private String extractDelimiter(String input) {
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

    private String extractNumbers(String input) {
        // 커스텀 구분자 있으면 "\n" 이후 부분 반환
        if (input.contains("//") && input.contains("\\n")) {
            int index = input.indexOf("\\n") + 2;
            return input.substring(index);
        }

        return input;
    }

    private int[] splitByDelimiter(String numbers, String delimiter) {
        // 구분자로 문자열 분리
        StringTokenizer st = new StringTokenizer(numbers, delimiter);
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

    private int sumNumbers(int[] tokes) {
        int total = 0;
        for (int num : tokes) {
            total += num;
        }

        return total;
    }
}
