package calculator;

import java.util.Arrays;

public class StringCalculator {

    // 요구사항: 입력 문자열에서 숫자를 추출해 합산
    // 1) 빈/null -> 0
    // 2) 기본 구분자: 쉼표(,) 콜론(:)
    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }
        String[] tokens = input.split("[,:]");  // 정규식: , 또는 :
        return Arrays.stream(tokens)
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .sum();
    }
}