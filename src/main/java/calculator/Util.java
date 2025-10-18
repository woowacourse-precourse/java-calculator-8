package calculator;

import java.util.ArrayList;
import java.util.List;

public final class Util {
    private Util() {}

    /**
     * 입력 문자열 시작부에서 연속된 커스텀 구분자 헤더 라인들을 모두 읽어 추출한다.
     * 각 헤더 라인은 정확히 "//<문자>\n" 형식이어야 하며, <문자>는 1글자이다.
     * 커스텀 구분자 표기가 없으면 빈 리스트를 반환한다.
     */
    static List<String> extractCustomDelimiters(String input) {
        List<String> delimiters = new ArrayList<>();
        if (input == null || input.isEmpty()) {
            return delimiters;
        }

        int index = 0;
        while (index + 2 <= input.length() && input.startsWith("//", index)) {
            int newlineIndex = input.indexOf('\n', index + 2);
            if (newlineIndex < 0) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }

            String header = input.substring(index + 2, newlineIndex);
            if (header.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 정확히 한 글자여야 합니다.");
            }

            delimiters.add(header);
            index = newlineIndex + 1; // 다음 라인으로 이동
        }
        return delimiters;
    }
}


