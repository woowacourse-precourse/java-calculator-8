package calculator;

import java.util.List;

public class Application {

    public static void main(String[] args) {

        InputReader reader = new InputReader();
        StringParser parser = new StringParser();
        Calculator calculator = new Calculator();

        try {
            // 정상 로직
            String inputString = reader.readInput("덧셈할 문자열을 입력해 주세요. ");
            List<Integer> numbers = parser.parse(inputString);
            int result = calculator.sum(numbers);
            System.out.println("결과 : " + result);

        } catch (IllegalArgumentException e) {
            // 사용자에게 오류 메시지를 출력합니다.
            System.err.println("잘못된 값이 입력되었습니다. 오류 메시지:");
            System.err.println(e.getMessage());

            throw e;

        } catch (Exception e) {
            // 예상치 못한 오류에 대한 처리
            System.err.println("예상치 못한 오류가 발생하여 프로그램을 종료합니다.");
            System.err.println(e.getMessage());

            throw new RuntimeException(e);
        }
    }
}