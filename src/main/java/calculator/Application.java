package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요");
        String input = Console.readLine(); //되기는 하네

        try {
            int result = CaC(input);
            System.out.println("결과 : " + result);

        } catch (IllegalArgumentException e) {
            System.err.println("오류가 발생했습니다: " + e.getMessage());
        }
    }

    public static int CaC(String input) { //Comma and Colons Detect Func

        if (input == null || input.isBlank()){
            return 0;
        }

        String[] numString = customsSymbol(input); //커스텀 구분자를 판별

        int sum = 0;
        for (String token : numString) {
            try{
                int number = Integer.parseInt(token.trim());

                if (number < 0 ) {
                    throw new IllegalArgumentException("음수는 입력이 안됩니다.");
                }

                sum += number;
            } catch (NumberFormatException e){
                throw new IllegalArgumentException("입력 문자열에 숫자가 아닌 값이 포함되어 있습니다.");
            }
        }
        return sum;
    }

    public static String[] customsSymbol(String input){ //커스텀 구분자를 파악하는 함수 쳐
        Matcher mat = Pattern.compile("//(.)\\\\n(.*)").matcher(input);
        String[] result;
        if (mat.matches()){
            String CustomSB = mat.group(1);
            String num = mat.group(2);

            result = num.split(Pattern.quote(CustomSB));
            return result;
        }
        result = input.split(",|:");
        return result;
    }
}
