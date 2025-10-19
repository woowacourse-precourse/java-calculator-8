package calculator.processor;

/**
 * 문자열을 계산하여 결과를 반환한다.
 * 4. calculate() 메소드 구현
 */
public class CalculationProcessor {

    /**
     * 입력 문자열을 매개변수로 받는다.
     * 빈 문자열인 경우 0을 반환한다.
     * 구분자를 기준으로 문자열을 분리한다.
     * 분리된 각 숫자를 정수 타입으로 변환한다.
     * 모든 숫자를 더한 합계를 반환한다.
     */
    public long calculate(String numbers, String[] separators) {
        if (numbers.isEmpty() || numbers.trim().isEmpty()) {
            return 0;
        }

        String[] tokens = splitBySeparators(numbers, separators);
        return sum(tokens);
    }

    /**
     * 구분자 배열을 사용하여 문자열을 분리한다.
     */
    private String[] splitBySeparators(String input, String[] separators) {
        String result = input;
        
        // 각 구분자를 임시 구분자로 대체
        for (int i = 0; i < separators.length; i++) {
            result = result.replace(separators[i], "|");
        }
        
        // 임시 구분자로 분리
        return result.split("\\|");
    }

    /**
     * 덧셈 연산을 수행한다.
     */
    private long sum(String[] tokens) {

        long result = 0;
        
        for (String token : tokens) {
            long number = parseNumber(token);
            result += number;
        }
        
        return result;
    }

    /**
     * 문자열 타입의 숫자를 정수로 변환한다.
     */
    private long parseNumber(String token) {

        return Long.parseLong(token.trim());

    }
}

