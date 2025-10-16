package calculator;

public class Calculator {
    public static int add(String input) {
        // 1. 입력값이 `null` 또는 빈 문자열("")일 경우 0을 반환한다.
        if (input == null || input.isEmpty()) {
            return 0;
        }
        // 2. 쉼표(,) 또는 콜론(:)을 구분자로 가지는 문자열을 전달받으면, 구분자를 기준으로 분리한 각 숫자의 합을 반환한다.
        // 3. 문자열 앞부분의 `"//"`와 `"\n"` 사이에 위치한 문자를 커스텀 구분자로 등록한다.
        // 4. 커스텀 구분자와 기본 구분자(쉼표, 콜론)는 함께 사용할 수 있다.
        // 5. 음수가 포함된 입력값이 주어질 경우 `IllegalArgumentException`을 발생시킨다.
        // 6. 잘못된 입력값으로 인해 예외가 발생하면 프로그램은 종료되어야 한다.
        // . 계산 결과는 `"결과 : X"` 형태로 출력한다.



        return 0;
    }

}
