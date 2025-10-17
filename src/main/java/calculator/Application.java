package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요");
        String input = Console.readLine();

        try {
            int result = calculate(input);
            System.out.println("결과 : " + result);

        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    //쉼표(,) 혹은 콜론(:)을 감지해 문자열을 분리 및 덧셈을 수행
    public static int calculate(String input) {

        if (input == null || input.isBlank()){
            return 0;
        }

        String[] numString = customSymbol(input); //커스텀 구분자를 판별

        int sum = 0;
        for (String token : numString) {
            try {
                int number = Integer.parseInt(token.trim());

                if (number < 0) {
                    throw new IllegalArgumentException();
                }

                sum += number;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException();
            }
        }
        return sum;
    }

    //커스텀 구분자를 파악하는 함수
    public static String[] customSymbol(String input){
        Matcher mat = Pattern.compile("//(.)\\\\n(.*)").matcher(input);
        String[] result;
        if (mat.matches()) {
            String customSymbol = mat.group(1);
            String num = mat.group(2);

            result = num.split(Pattern.quote(customSymbol));
            return result;
        }
        result = input.split(",|:");
        return result;
    }
}
