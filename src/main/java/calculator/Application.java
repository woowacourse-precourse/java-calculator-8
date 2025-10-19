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
        input = input.replace("\\n", "\n");  // '\n' 문자열을 실제 개행처럼 인식하게 변환

// 3) 빈 입력 처리
        if (input == null || input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        // 4) 커스텀 구분자 처리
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

        // 5) 기본 구분자 처리 (쉼표, 콜론)
        int sum = sumByDefaultDelimiters(input);
        System.out.println("결과 : " + sum);
    }

    // 단일 구분자 기준 분리/검증/합산 (양수만 허용)
    private static int sumBySingleDelimiter(String body, String delimiter) {
        String[] tokens = body.split(Pattern.quote(delimiter), -1); // 쉼표 또는 콜론, 빈 토큰 유지
        return sumValidated(tokens);
    }

    //기본 구분자(쉼표, 콜론) 기준 분리/검증/합산
    private static int sumByDefaultDelimiters(String body) {
        String[] tokens = body.split("[,:]", -1); // 쉼표 또는 콜론, 빈 토큰 유지
        return sumValidated(tokens);
    }

    // 숫자 검증 및 변환 메서드
    private static int parsePositiveInt(String token) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException("비어 있는 숫자 토큰이 있습니다.");
        }
        if (!token.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }
        int value = Integer.parseInt(token);
        if (value <= 0) {
            throw new IllegalArgumentException("양수만 허용됩니다: " + value);
        }
        return value;
    }

    // 공통 합산 메서드 (parsePositiveInt 사용)
    private static int sumValidated(String[] tokens) {
        int sum = 0;
        for (String t : tokens) {
            sum += parsePositiveInt(t);
        }
        return sum;
    }
}