package calculator;

public class Calculator {
    public static int add(String input) {
        // 1. 입력값이 `null` 또는 빈 문자열("")일 경우 0을 반환한다.
        if (input == null || input.isEmpty()) {
            return 0;
        }
        // 2. 쉼표(,) 또는 콜론(:)을 구분자로 가지는 문자열을 전달받으면, 구분자를 기준으로 분리한 각 숫자의 합을 반환한다.
        String[] delimiter = input.split("[,:]");//기본 구문자 지정
        int sum = 0; //문자열 합
        for (String numStr : delimiter){
            sum += Integer.parseInt(numStr); //각 문자열 숫자 정수로 변환하여 더하기
        }

        //3. 문자열 앞부분의 `"//"`와 `"\n"` 사이에 위치한 문자를 커스텀 구분자로 등록한다.
        //4. 음수가 포함된 잘못된 입력값이 주어질 경우 `IllegalArgumentException`을 발생시킨 후 종료되어야 한다.



        return sum; //문자열의 합 반환
    }

}
