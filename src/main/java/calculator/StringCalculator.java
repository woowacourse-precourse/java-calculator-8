package calculator;

public class StringCalculator {

    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 커스텀 구분자 또는 기본 구분자 추출
        Parser parser = new Parser(input);
        String[] tokens = parser.parse();

        // 숫자 검증 및 합계 계산
        int sum = 0;
        for (String token : tokens) {
            int number = Validator.parsePositiveNumber(token);
            sum += number;
        }

        return sum;
    }
}