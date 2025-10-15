package calculator;

import camp.nextstep.edu.missionutils.Console;

/**
 * 문자열 덧셈 계산기 애플리케이션
 * 
 * 사용자로부터 문자열을 입력받아 숫자를 추출하고 덧셈 결과를 출력한다.
 * 기본 구분자(쉼표, 콜론)와 커스텀 구분자(//구분자\n 형식)를 지원한다.
 */
public class Application {
    
    /**
     * 애플리케이션 진입점
     * 
     * @param args 명령행 인수
     */
    public static void main(String[] args) {
        StringCalculator calculator = new StringCalculator();
        
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        
        int result = calculator.calculate(input);
        System.out.println("결과 : " + result);
    }
}

/**
 * 문자열을 파싱하여 덧셈을 수행하는 계산기
 * 
 * 구분자를 기준으로 숫자를 분리하고 합계를 계산한다.
 * 양수만 허용하며 오버플로우를 검증한다.
 */
class StringCalculator {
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

/**
 * 구분자 파싱 결과를 담는 불변 객체
 * 
 * 구분자와 숫자 문자열을 분리하여 저장한다.
 */
class ParsedInput {
    private final String delimiter;
    private final String numbers;
    
    /**
     * 파싱 결과 객체를 생성한다.
     * 
     * @param delimiter 정규식 패턴 형태의 구분자
     * @param numbers 숫자 문자열
     */
    public ParsedInput(String delimiter, String numbers) {
        this.delimiter = delimiter;
        this.numbers = numbers;
    }
    
    /**
     * 구분자 패턴을 반환한다.
     * 
     * @return 정규식 형태의 구분자 패턴
     */
    public String getDelimiter() {
        return delimiter;
    }
    
    /**
     * 숫자 문자열을 반환한다.
     * 
     * @return 구분자로 분리될 숫자 문자열
     */
    public String getNumbers() {
        return numbers;
    }
}

/**
 * 입력 문자열에서 구분자를 추출하고 숫자 부분과 분리하는 파서
 * 
 * 기본 구분자(쉼표, 콜론)와 커스텀 구분자(//구분자\n 형식)를 처리한다.
 */
class DelimiterParser {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_PREFIX = "//";
    
    /**
     * 입력 문자열을 파싱하여 구분자와 숫자 부분을 분리한다.
     * 
     * @param input 파싱할 입력 문자열
     * @return 파싱 결과
     * @throws IllegalArgumentException 잘못된 커스텀 구분자 형식인 경우
     */
    public ParsedInput parse(String input) {
        if (!input.startsWith(CUSTOM_PREFIX)) {
            return new ParsedInput(DEFAULT_DELIMITER, input);
        }
        
        return parseCustomDelimiter(input);
    }
    
    private ParsedInput parseCustomDelimiter(String input) {
        int delimiterEnd = findDelimiterEnd(input);
        String customDelimiter = extractAndValidateCustomDelimiter(input, delimiterEnd);
        String delimiter = "[,:" + customDelimiter + "]";
        String numbers = extractNumbers(input, delimiterEnd);
        
        return new ParsedInput(delimiter, numbers);
    }
    
    private int findDelimiterEnd(String input) {
        int delimiterEnd = input.indexOf("\\n");
        if (delimiterEnd == -1) {
            delimiterEnd = input.indexOf("\n");
        }
        if (delimiterEnd == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다. //구분자\\n 형식으로 입력해주세요.");
        }
        return delimiterEnd;
    }
    
    private String extractAndValidateCustomDelimiter(String input, int delimiterEnd) {
        String customDelimiter = input.substring(2, delimiterEnd);
        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
        }
        if (customDelimiter.length() > 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 문자만 가능합니다: " + customDelimiter);
        }
        return customDelimiter;
    }
    
    private String extractNumbers(String input, int delimiterEnd) {
        int numbersStart = delimiterEnd + (input.charAt(delimiterEnd) == '\\' ? 2 : 1);
        return input.substring(numbersStart);
    }
}

/**
 * 숫자 문자열의 유효성을 검증하는 검증기
 * 
 * 형식 검증, 파싱, 범위 검증을 수행하여 양수만 허용한다.
 */
class NumberValidator {
    
    /**
     * 숫자 문자열을 검증하고 정수로 변환한다.
     * 
     * @param number 검증할 숫자 문자열
     * @return 변환된 정수
     * @throws IllegalArgumentException 검증 실패 시
     */
    public int validate(String number) {
        validateFormat(number);
        int num = parseInt(number);
        validateRange(num);
        return num;
    }
    
    private void validateFormat(String number) {
        if (number.contains(" ")) {
            throw new IllegalArgumentException("공백은 허용되지 않습니다: " + number);
        }
    }
    
    private int parseInt(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자입니다: " + number);
        }
    }
    
    private void validateRange(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
        }
        if (num == 0) {
            throw new IllegalArgumentException("0은 허용되지 않습니다. 양수만 입력해주세요.");
        }
    }
}
