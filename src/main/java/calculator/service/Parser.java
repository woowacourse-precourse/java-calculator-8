package calculator.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Parser {
    private final List<Character> defaultSeparators = Arrays.asList(',', ':');

    private char getCustomSeparator(String data) {
        if (data.startsWith("//")) {
            if (data.indexOf("\\n") != 3) {
                throw new IllegalArgumentException("커스텀 구분자 입력 형식이 정상적이지 않습니다.");
            }
            return data.charAt(2);
        }

        return ',';
    }


}
