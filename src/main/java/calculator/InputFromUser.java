package calculator;

import camp.nextstep.edu.missionutils.Console;

public class InputFromUser {
    // 사용자에게 입력을 받는 메서드
    public InputExpression readExpression() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        return new InputExpression(input);
    }
}


