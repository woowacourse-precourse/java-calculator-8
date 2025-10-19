package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class InOutView {
    private static final String INPUT_MSG = "덧셈할 문자열을 입력해 주세요.";
    private static final String OUTPUT_MSG = "결과 : ";

    public String input(){
        System.out.println(INPUT_MSG);
        String input;
        try{
            input = Console.readLine();
        } catch(Exception e){
            throw new IllegalArgumentException(e);
        }
        return input.trim();
    }

    public void output(int result){
        System.out.println(OUTPUT_MSG + result);
    }
}
