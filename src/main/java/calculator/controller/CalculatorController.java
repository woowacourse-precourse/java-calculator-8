package calculator.controller;

import calculator.model.Expression;
import calculator.view.InputView;
import calculator.view.OutputView;

// MVC 패턴의 Controller 
public class CalculatorController {
    
    // 사용자 입력을 담당하는 View 컴포넌트
    private final InputView inputView;
    
    // 결과 출력을 담당하는 View 컴포넌트
    private final OutputView outputView;
    
    // 의존성 주입을 통해 View 컴포넌트들을 주입
    public CalculatorController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }
    
    // 계산기 애플리케이션의 메인 실행 
    public void run() {
        // 1. 사용자 입력 받기
        String input = inputView.readExpression();
        
        // 2. 입력 문자열을 도메인 모델로 변환
        Expression expression = Expression.from(input);
        
        // 3. 계산 수행
        int result = expression.sum();
        
        // 4. 결과 출력
        outputView.printResult(result);
    }
}
