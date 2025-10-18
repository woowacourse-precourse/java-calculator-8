package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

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

    /**
     * 입력 문자열을 검사해 문제가 있으면 IllegalArgumentException을 던진다.
     * - 공백은 제거 후 검사한다.
     * - 음수 숫자 포함 시 예외.
     * - 숫자가 아닌 문자가 등장했을 때, 해당 문자가 제공된 구분자 목록에 없다면 예외.
     */
    static void validateInput(String input, List<String> delimiters) {
        if (input == null || input.isEmpty()) {
            return;
        }

        // 헤더(//...\n ...) 제거: 형식 검증은 하지 않음 (존재 시 스킵만 수행)
        int index = 0;
        while (index + 2 <= input.length() && input.startsWith("//", index)) {
            int newlineIndex = input.indexOf('\n', index + 2);
            if (newlineIndex < 0) {
                // 헤더가 끝나지 않은 경우, 본문이 없다고 간주하고 종료
                return;
            }
            index = newlineIndex + 1; // 다음 라인으로 이동
        }

        String content = input.substring(index);
        if (content.isEmpty()) {
            return;
        }

        // 모든 공백 제거 후 검사 수행
        content = content.replaceAll("\\s+", "");

        // 음수 숫자 존재 여부 검사 (공백 제거 이후 수행)
        if (Pattern.compile("-\\d+").matcher(content).find()) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다.");
        }

        // 허용 문자 집합: 숫자 또는 제공된 단일-문자 구분자 중 하나
        for (int i = 0; i < content.length(); i++) {
            char ch = content.charAt(i);
            if (Character.isDigit(ch)) {
                continue;
            }
            boolean isDelimiter = false;
            for (String d : delimiters) {
                if (d != null && d.length() == 1 && d.charAt(0) == ch) {
                    isDelimiter = true;
                    break;
                }
            }
            if (!isDelimiter) {
                throw new IllegalArgumentException("허용되지 않은 문자: " + ch);
            }
        }
    }
}


