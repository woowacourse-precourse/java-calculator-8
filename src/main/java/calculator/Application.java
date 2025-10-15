package calculator;

import camp.nextstep.edu.missionutils.Console;

/**
 * 문자열 덧셈 계산기
 * 입력된 문자열에서 숫자를 추출하여 합계를 계산한다.
 */
public class Application {
    
    /**
     * 프로그램 진입점
     */
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        
        int result = calculate(input);
        System.out.println("결과 : " + result);
    }
    
    /**
     * 입력된 문자열을 계산하여 결과를 반환한다.
     * 
     * @param input 계산할 문자열
     * @return 계산 결과
     */
    private static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        
        String delimiter = "[,:]";
        String numbers = input;
        
        if (input.startsWith("//")) {
            int delimiterEnd = input.indexOf("\\n");
            if (delimiterEnd == -1) {
                delimiterEnd = input.indexOf("\n");
            }
            if (delimiterEnd == -1) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다. //구분자\\n 형식으로 입력해주세요.");
            }
            String customDelimiter = input.substring(2, delimiterEnd);
            if (customDelimiter.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
            }
            if (customDelimiter.length() > 1) {
                throw new IllegalArgumentException("커스텀 구분자는 한 문자만 가능합니다: " + customDelimiter);
            }
            delimiter = "[,:" + customDelimiter + "]";
            int numbersStart = delimiterEnd + (input.charAt(delimiterEnd) == '\\' ? 2 : 1);
            numbers = input.substring(numbersStart);
        }
        
        String[] numberArray = numbers.split(delimiter);
        int sum = 0;
        
        for (String number : numberArray) {
            if (!number.isEmpty()) {
                if (number.contains(" ")) {
                    throw new IllegalArgumentException("공백은 허용되지 않습니다: " + number);
                }
                try {
                    int num = Integer.parseInt(number);
                    if (num < 0) {
                        throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
                    }
                    if (num == 0) {
                        throw new IllegalArgumentException("0은 허용되지 않습니다. 양수만 입력해주세요.");
                    }
                    if (sum > Integer.MAX_VALUE - num) {
                        throw new IllegalArgumentException("계산 결과가 너무 큽니다. 오버플로우가 발생했습니다.");
                    }
                    sum += num;
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("유효하지 않은 숫자입니다: " + number);
                }
            }
        }
        
        return sum;
    }
}
