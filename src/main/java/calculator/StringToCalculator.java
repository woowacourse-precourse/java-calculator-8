package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringToCalculator {

    public static int calculate(String input){
        if(input == null || input.isEmpty()){ // 값이 비어있는 경우
            return 0;
        }

        String delimiter = ",|:"; // 기본 구분자
        String numbers = input;


        int sum = 0;

        if (input.startsWith("\\")) { // 커스텀구분자 처리
            Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(input);

            if(matcher.find()){
                delimiter = matcher.group(1);
                numbers = matcher.group(2);
            }
        }






        return sum;
    }

}
