package calculator;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Application {
    public static void main(String[] args) {

    }

    public static int calculate(String input) {

        // 입력이 없을 경우 더할 숫자가 없으므로 0 반환
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 기본 구분자(쉼표, 콜론) 등록
        Set<String> delimiters = new HashSet<>(Arrays.asList(",", ":"));
        String numbers = input;

        // 커스텀 구분자를 등록
        while (numbers.startsWith("//")) {
            int pos = numbers.indexOf("\\n");
            if (pos < 0) {
                throw new IllegalArgumentException("\\n 이 없습니다. (문자 그대로 입력해야 함)");
            }

            String header = numbers.substring(2, pos);
            if (header.isEmpty()) {
                throw new IllegalArgumentException("구분자가 비어 있습니다.");
            }
            for (char c : header.toCharArray()) {
                if (Character.isDigit(c)) {
                    throw new IllegalArgumentException("숫자는 구분자로 사용할 수 없습니다: " + header);
                }
            }

            delimiters.add(header);

            numbers = numbers.substring(pos + 2);
        }

        return 0; // TODO: 파싱 이후 계산 로직 구현
    }


}
