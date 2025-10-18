package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        /** Step 1 : 한 줄 입력받기 */
        System.out.println("덧셈할 문자열을 입력해 주세요 >> ");
        String input = Console.readLine();

        // System.out.println("입력한 문자열 : [" + input + "]");

        /** Step 2 : 커스텀 구분자 확인 */
        List<String> divisors = getDivisors(input);
    }

    /** Step 2 : 커스텀 구분자 생성 */
    public static List<String> getDivisors(String input) {
        List<String> divisors = new ArrayList<>();
        divisors.add(",");
        divisors.add(":");

        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n"); // 테스트 코드 기반 입력 대응
            if (newlineIndex == -1) newlineIndex = input.indexOf("\n"); // 실제 개행 대응

            if (newlineIndex != -1) {
                String customDelimiter = input.substring(2, newlineIndex);

                // 커스텀 구분자가 비어있지 않고 기존 구분자와 겹치지 않을 때만 추가
                if (!customDelimiter.isEmpty() && !divisors.contains(customDelimiter)) {
                    divisors.add(customDelimiter);
                } else if (divisors.contains(customDelimiter)) {
                    System.out.println("기존 구분자(" + customDelimiter + ")는 이미 등록되어 있습니다.");
                }
            }
        }

        return divisors;
    }
}