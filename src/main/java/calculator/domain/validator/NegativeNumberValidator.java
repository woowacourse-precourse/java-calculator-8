package calculator.domain.validator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NegativeNumberValidator implements Validator {

    @Override
    public void validate(String input) {
        if (input == null || input.isEmpty()) {
            return;
        }

        // ⚙️ 커스텀 구분자 정의 부분 제거
        // 예: //-\n1-2,3 → 1-2,3
        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n");
            if (newlineIndex != -1) {
                input = input.substring(newlineIndex + 2);
            }
        }

        // ⚙️ 음수 검증
        Pattern negativePattern = Pattern.compile("(^|[^\\d])-\\d+");
        Matcher matcher = negativePattern.matcher(input);

        if (matcher.find()) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + matcher.group());
        }
    }
}