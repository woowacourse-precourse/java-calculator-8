package calculator;

import calculator.controller.CalculatorController;

/**
 * 애플리케이션의 메인 클래스입니다.
 */
public class Application {

    /**
     * 애플리케이션을 실행합니다.
     * CalculatorController를 생성하고 실하여 프로그램의 시작점 역할을 수행합니다.
     *
     * @param args 프로그램 실행 시 전달되는 명령줄 인자 (사용 X)
     */
    public static void main(String[] args) {
        CalculatorController controller = new CalculatorController();
        controller.run();
    }
}
