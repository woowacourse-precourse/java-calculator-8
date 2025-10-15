package calculator;

/**
 * 문자열을 파싱하여 덧셈을 수행하는 계산기
 * 
 * 구분자를 기준으로 숫자를 분리하고 합계를 계산한다.
 * 양수만 허용하며 오버플로우를 검증한다.
 */
public class StringCalculator {
    private final DelimiterParser delimiterParser;
    private final NumberValidator numberValidator;
    
    /**
     * 구분자 파서와 숫자 검증기를 초기화한다.
     */
    public StringCalculator() {
        this.delimiterParser = new DelimiterParser();
        this.numberValidator = new NumberValidator();
    }
    
    /**
     * 입력 문자열을 파싱하여 덧셈 결과를 반환한다.
     * 
     * @param input 계산할 문자열 (null 또는 빈 문자열인 경우 0 반환)
     * @return 덧셈 결과
     * @throws IllegalArgumentException 잘못된 형식이거나 유효하지 않은 숫자가 포함된 경우
     */
    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        
        ParsedInput parsed = delimiterParser.parse(input);
        String[] numbers = parsed.getNumbers().split(parsed.getDelimiter());
        
        return calculateSum(numbers);
    }
    
    /**
     * 숫자 배열의 합계를 계산한다.
     * 
     * @param numbers 숫자 문자열 배열
     * @return 합계
     * @throws IllegalArgumentException 숫자 검증 실패 또는 오버플로우 발생 시
     */
    private int calculateSum(String[] numbers) {
        int sum = 0;
        
        for (String number : numbers) {
            if (!number.isEmpty()) {
                int num = numberValidator.validate(number);
                validateOverflow(sum, num);
                sum += num;
            }
        }
        
        return sum;
    }
    
    /**
     * 덧셈 시 오버플로우 발생 여부를 검증한다.
     * 
     * @param sum 현재 합계
     * @param num 더할 숫자
     * @throws IllegalArgumentException 오버플로우 발생 시
     */
    private void validateOverflow(int sum, int num) {
        if (sum > Integer.MAX_VALUE - num) {
            throw new IllegalArgumentException("계산 결과가 너무 큽니다. 오버플로우가 발생했습니다.");
        }
    }
}