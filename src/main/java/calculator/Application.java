package calculator;

import camp.nextstep.edu.missionutils.Console;

/**
 * 문자열 덧셈 계산기 애플리케이션
 * 
 * 사용자로부터 문자열을 입력받아 숫자를 추출하고 덧셈 결과를 출력한다.
 * 기본 구분자(쉼표, 콜론)와 커스텀 구분자(//구분자\n 형식)를 지원한다.
 */
public class Application {
    
    /**
     * 애플리케이션 진입점
     * 
     * @param args 명령행 인수
     */
    public static void main(String[] args) {
        StringCalculator calculator = new StringCalculator();
        
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        
        int result = calculator.calculate(input);
        System.out.println("결과 : " + result);
    }
}
