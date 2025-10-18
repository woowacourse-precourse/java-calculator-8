package calculator.domain;

import java.util.Arrays;

public class Calculator {
    public int add(String string) {
        if (string.isEmpty()) {
            return 0;
        }

        // 기본 구분자(쉼표(,) 또는 콜론(:))로 숫자 분리하기
        String[] numbers = string.split("[,:]");

        return Arrays
                .stream(numbers)
                .mapToInt(Integer::parseInt)
                .sum();
    }
}
