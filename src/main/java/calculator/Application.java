package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;

public class Application {

    private static int sum = 0;

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        System.out.println(input);

        //각 위치를 잘라내자.
        int slashNIndex = input.indexOf("\\n") + 2;
        String customeDelimeterInfoString = input.substring(0, slashNIndex);
        customeDelimeterInfoString = customeDelimeterInfoString.replace("\\n", "");
        customeDelimeterInfoString = customeDelimeterInfoString.replace("//", "");
        System.out.println(customeDelimeterInfoString);

        String numbersAndDelimeters = input.substring(slashNIndex);
        Arrays.stream(numbersAndDelimeters.split("[,:" + customeDelimeterInfoString + "]"))
                .forEach(Application::isNumber);

        System.out.println("결과 : " + sum);
    }

    private static void isNumber(String s) {
        try {
            Integer.parseInt(s);
            sum += Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }
}
