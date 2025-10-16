package calculator.service;

import calculator.domain.Delimiter;

public class CalculatorService {

    public int calculate(String input) {
        // 구분자 추출
        Delimiter delimiter = Delimiter.from(Delimiter.extractDelimiter(input));
        // 숫자 문자열 추출
        String numberString = extractNumbers(input);
        // 문자열 분리
        int[] tokens = delimiter.splitByDelimiter(numberString);

        return sumNumbers(tokens);
    }

    private String extractNumbers(String input) {
        // 커스텀 구분자 있으면 "\n" 이후 부분 반환
        if (input.contains("//") && input.contains("\\n")) {
            int index = input.indexOf("\\n") + 2;
            return input.substring(index);
        }

        return input;
    }

    private int sumNumbers(int[] tokes) {
        int total = 0;
        for (int num : tokes) {
            total += num;
        }

        return total;
    }
}
