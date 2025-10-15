package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;

public class Application {

    private static int sum = 0;

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        System.out.println(input);

        String numbersAndDelimeters = input;

        //각 위치를 잘라내자.
        int slashNIndex = input.indexOf("\\n");
        if (slashNIndex != -1) {
            slashNIndex += 2;
            String customeDelimeterInfoString = input.substring(0, slashNIndex);
            customeDelimeterInfoString = customeDelimeterInfoString.replace("\\n", "");
            customeDelimeterInfoString = customeDelimeterInfoString.replace("//", "");
            System.out.println(customeDelimeterInfoString);

            numbersAndDelimeters = numbersAndDelimeters.substring(slashNIndex);

            Arrays.stream(numbersAndDelimeters.split("[,:" + customeDelimeterInfoString + "]"))
                    .forEach(Application::isNumber);
        } else {
            Arrays.stream(numbersAndDelimeters.split("[,:]"))
                    .forEach(Application::isNumber);
        }

        System.out.println("결과 : " + sum);
    }

    private static void isNumber(String s) {
        try {

            int pureNumber = Integer.parseInt(s);
            if (pureNumber < 0) {
                throw new IllegalArgumentException();
            }
            sum += pureNumber;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }
}
