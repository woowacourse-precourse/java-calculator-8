package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;


public class Application {
    public static void main(String[] args) {

        String input = "";
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        input = System.console().readLine();

        if(input.isEmpty())
            input = "0";

        String delimiter = "";
        if(input.startsWith("//")){
            int nl = input.indexOf("\\n");
            if(nl == -1) nl = input.indexOf("\n");
            if(nl == -1) throw new IllegalArgumentException();
            delimiter =  input.substring(2, nl);
            if(delimiter.length() != 1) throw new IllegalArgumentException();
            if (Character.isDigit(delimiter.charAt(0))) throw new IllegalArgumentException();
            input = input.substring(nl + 2);
        }

        System.out.println("커스텀 구분자 : " + delimiter);
        System.out.println("결과 : " + input);

    }
}
