package calculator;

import java.util.List;

public class Application {

    public static void main(String[] args) {

        InputReader reader = new InputReader();
        StringParser parser = new StringParser();
        Calculator calculator = new Calculator();

        try {
            // InputReader 호출
            String inputString = reader.readInput("덧셈할 문자열을 입력해 주세요. (예: 1,2:3 또는 //;\n1;2)");

            // StringParser 호출
            List<Integer> numbers = parser.parse(inputString);

            // Calculator 호출
            int result = calculator.sum(numbers);

            // 결과 출력
            System.out.println("결과 : " + result);

        } catch (IllegalArgumentException e) {
            // 잘못된 입력 예외 처리
            System.err.println("잘못된 값이 입력되었습니다. 오류 메시지:");
            System.err.println(e.getMessage());

            System.exit(1);

        } catch (Exception e) {
            // 그 밖의 예외
            System.err.println("예상치 못한 오류가 발생하여 프로그램을 종료합니다.");
            System.err.println(e.getMessage());

            System.exit(1);
        }
    }
}