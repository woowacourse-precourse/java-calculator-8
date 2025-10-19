package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    // 계산할 식 입력 받기
    public String inputExpression() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        return Console.readLine();
    }
}
