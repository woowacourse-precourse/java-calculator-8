package calculator.view;


import camp.nextstep.edu.missionutils.Console;

import static java.util.regex.Pattern.*;

public class View {

    public String inputNumbers() {
        System.out.println("덧셈할 문자열을 입력해 주세요");
        String input = Console.readLine();
        if (compile("[a-zA-Z가-힣]").matcher(input).find()) {
            throw new IllegalArgumentException("문자를 입력하면 안됩니다.");
        }
        return input;
    }

    public void outputView(int calculatedResult) {
        System.out.println("결과: " + calculatedResult);
    }
}
