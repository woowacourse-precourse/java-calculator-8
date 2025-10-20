package calculator;

import calculator.controller.CalculatorController;
import calculator.view.InputView;
import calculator.view.OutputView;

// 문자열 덧셈 계산기의 진입점 클래스
public class Application {
    public static void main(String[] args) {
        try {
            // MVC 컴포넌트들을 생성하고 조합
            InputView inputView = new InputView();
            OutputView outputView = new OutputView();
            CalculatorController controller = new CalculatorController(inputView, outputView);
            
            // 계산기 실행
            controller.run();
        } catch (IllegalArgumentException e) {
            // 비즈니스 로직 예외: 잘못된 입력 형식, 음수, 비숫자 등
            System.err.println("오류: " + e.getMessage());
        } catch (Exception e) {
            // 시스템 예외: 예상치 못한 오류
            System.err.println("예상치 못한 오류가 발생했습니다: " + e.getMessage());
        }
    }
}
