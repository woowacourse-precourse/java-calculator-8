package calculator.view;

/**
 * 출력 전담
 */
public class OutputView {

    public void printPrompt() {
        System.out.println("덧셈할 문자열을 입력해주세요.");
    }

    public void printResult(int result) {
        System.out.println("결과 : "+result);
    }
}
