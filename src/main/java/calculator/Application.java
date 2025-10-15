package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;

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
        return inputText().split(divide);
    }

    public static int sum(){
        int sum = 0;
        String[] splitText = splitInputText();
        for(int i = 0; i < splitText.length; i++){
            sum += Integer.parseInt(splitText[i]);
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
