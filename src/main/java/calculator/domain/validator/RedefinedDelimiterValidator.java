package calculator.domain.validator;

import java.util.List;

public class RedefinedDelimiterValidator implements Validator {
    private static final List<String> DEFAULT_DELIMITERS = List.of(",", ":");

    @Override
    public void validate(String input) {
        if (!input.startsWith("//")) {
            return; // 커스텀 구분자 없으면 통과
        }

        int newlineIndex = input.indexOf("\\n");
        if (newlineIndex == -1) {
            return; // 형식 오류는 다른 validator가 처리
        }

        String custom = input.substring(2, newlineIndex);
        if (DEFAULT_DELIMITERS.contains(custom)) {
            throw new IllegalArgumentException("이미 지정된 기본 구분자를 재정의할 수 없습니다: '" + custom + "'");
        }
    }
}
