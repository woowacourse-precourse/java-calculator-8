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
            String customDelimiter = input.substring(2, delimiterEnd);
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
                    sum += num;
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("유효하지 않은 숫자입니다: " + number);
                }
            }
        }
        
        return sum;
    }
}
