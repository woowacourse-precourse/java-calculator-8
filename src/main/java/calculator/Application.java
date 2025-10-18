package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    //입력받는 함수
    public static String inputText(){
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        if(input.isEmpty()){
            return "0";
        }
        return input;
    }

    public static String[] splitInputText(){
        String divide = "[,|:]";
        String input = inputText();
        // 커스텀 구분자 적용
        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(input);
        if(matcher.find()){
            String customDivide = matcher.group(1);
            return matcher.group(2).split(Pattern.quote(customDivide)+"|"+divide);
        }
        else{
            return input.split(divide);
        }
    }

    public static int sum(){
        int sum = 0;
        String[] splitText = splitInputText();
        for(int i = 0; i < splitText.length; i++){
            int stringToInt = Integer.parseInt(splitText[i]);
            sum += stringToInt;
            if(stringToInt <0){
                throw new IllegalArgumentException("양수만 입력해주세요.");
            }
        }
        return sum;
    }


    public static void printResult(){
        System.out.println("결과 : " + sum());
    }


    public static void main(String[] args) {

       printResult();
    }
}
