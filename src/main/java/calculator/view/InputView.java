package calculator.view;

import camp.nextstep.edu.missionutils.Console;

// MVC 패턴의 View 
public class InputView {
    // 사용자에게 표시할 입력 요청 메시지
    private static final String INPUT_PROMPT = "덧셈할 문자열을 입력해 주세요.";
    
    // 사용자로부터 계산할 문자열을 입력받아 반환
    public String readExpression() {
        System.out.println(INPUT_PROMPT);
        return Console.readLine();
    }
}
