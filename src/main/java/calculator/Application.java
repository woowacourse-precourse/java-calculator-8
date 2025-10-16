package calculator;
import calculator.controller.CalculatorController;

// 애플리케이션 시작점. 컨트롤러 실행만 위임한다.
public class Application {
    public static void main(String[] args) {
        new CalculatorController().run();
    }
}