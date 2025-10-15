package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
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

    }
}
