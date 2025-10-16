package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    static String INPUT_MSG = "덧셈할 문자열을 입력해 주세요.";

    public String getInputStr(){
        System.out.println(INPUT_MSG);
        String str = Console.readLine();
        validateString(str);
        return str;
    }

    public void validateString(String str){
        if (str.isEmpty()){
            throw new IllegalArgumentException("문자열을 반드시 입력하셔야 합니다.");
        }
    }
}
