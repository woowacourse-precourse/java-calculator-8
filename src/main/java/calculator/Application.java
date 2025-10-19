package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    // 임시 메서드
    private static double calculateSum(String text){
        // 이후에 StringCal 호출
        return 0;
    }

    public static void main(String[] args) {
        // Feat 1: I/O
        try {
            // 1. 입력 안내
            System.out.println("덧셈할 문자열을 입력해주세요");
            // 2. 사용자 입력
            String input = Console.readLine();
            // 3. 연산 수행
            double result = calculateSum(input);
            // 4. 결과 출력
            System.out.println("결과: " + result);
        }
        catch (Exception e) {
            // 임시 오류 처리
            System.err.println("error - progroam end");
        }
    }
}
