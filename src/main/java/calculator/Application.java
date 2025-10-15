package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        
        try {
            int result = calculate(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }
    
    private static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }
        
        input = input.replace("\\n", "\n");
        
        String delimiter = ",|:";
        String numbers = input;
        
        if (input.startsWith("//")) {
            int delimiterEnd = input.indexOf("\n");
            if (delimiterEnd == -1) {
                throw new IllegalArgumentException();
            }
            delimiter = Pattern.quote(input.substring(2, delimiterEnd));
            numbers = input.substring(delimiterEnd + 1);
        }
        
        String[] tokens = numbers.split(delimiter);
        int sum = 0;
        
        for (String token : tokens) {
            if (!token.isEmpty()) {
                try {
                    int number = Integer.parseInt(token);
                    if (number < 0) {
                        throw new IllegalArgumentException();
                    }
                    sum += number;
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException();
                }
            }
        }
        
        return sum;
    }
}
