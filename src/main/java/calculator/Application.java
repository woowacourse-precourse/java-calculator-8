package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        // 1) 안내 문구 출력
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        // 2) 사용자 입력 받기
        String input = Console.readLine();
        input = input.replace("\\n", "\n");  // 로컬 수동 테스트용

        // 3) 빈 입력 처리
        if (input == null || input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        // 4) 커스텀 구분자 처리 (기본 구분자는 4단계에서)
        if (input.startsWith("//")) {
            int nl = input.indexOf('\n');
            if (nl < 0) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }
            String custom = input.substring(2, nl);
            if (custom.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
            }
            String body = input.substring(nl + 1);
            int sum = sumBySingleDelimiter(body, custom);
            System.out.println("결과 : " + sum);
            return;
        }

        // 5) (임시) 기본 구분자는 다음 단게에서 처리
        //    지금은 확인용으로 입력 그대로 출력만 유지
        System.out.println(input);
    }

    // 단일 구분자 기준 분리/검증/합산 (양수만 허용)
    private static int sumBySingleDelimiter(String body, String delimiter)  {
        String[] tokens = body.split(Pattern.quote(delimiter), -1); // 빈 토큰도 잡아 검증
        int sum = 0;
        for (String t : tokens) {
            if (t.isEmpty()) {
                throw new IllegalArgumentException("비어 있는 숫자 토큰이 있습니다.");
            }
            if (!t.chars().allMatch(Character::isDigit)) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + t);
            }
            int value = Integer.parseInt(t);
            if (value <= 0) {
                throw new IllegalArgumentException("양수만 허용됩니다: " + value);
            }
            sum += value;
        }
        return sum;
    }
}
