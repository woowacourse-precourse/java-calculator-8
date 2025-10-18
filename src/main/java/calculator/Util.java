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
        // 입력 정규화: CRLF -> LF, 리터럴 "\n" -> 실제 개행
        if (input != null) {
            input = input.replace("\r\n", "\n").replace("\\n", "\n");
        }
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
     * 입력을 검증하고 숫자 리스트로 파싱해 반환한다.
     * - 공백 제거 후 검사/파싱
     * - 음수 또는 구분자 외 문자가 있으면 IllegalArgumentException
     */
    static List<Integer> parseNumbers(String input, List<String> delimiters) {
        List<Integer> numbers = new ArrayList<>();
        // 입력 정규화: CRLF -> LF, 리터럴 "\n" -> 실제 개행
        if (input != null) {
            input = input.replace("\r\n", "\n").replace("\\n", "\n");
        }
        if (input == null || input.isEmpty()) {
            return numbers;
        }

        // 헤더(//...\n ...) 제거: 형식 검증은 하지 않음 (존재 시 스킵만 수행)
        int index = 0;
        while (index + 2 <= input.length() && input.startsWith("//", index)) {
            int newlineIndex = input.indexOf('\n', index + 2);
            if (newlineIndex < 0) {
                // 헤더가 끝나지 않은 경우, 본문이 없다고 간주하고 종료
                return numbers;
            }
            index = newlineIndex + 1; // 다음 라인으로 이동
        }

        String content = input.substring(index);
        if (content.isEmpty()) {
            return numbers;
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
        // 분리 및 파싱
        String splitRegex = buildSplitRegex(delimiters);
        String[] tokens = content.split(splitRegex);
        for (String token : tokens) {
            if (token == null || token.isEmpty()) {
                continue;
            }
            numbers.add(Integer.parseInt(token));
        }
        return numbers;
    }

    private static String buildSplitRegex(List<String> delimiters) {
        List<String> quoted = new ArrayList<>();
        for (String d : delimiters) {
            if (d == null || d.isEmpty()) {
                continue;
            }
            quoted.add(Pattern.quote(d));
        }
        if (quoted.isEmpty()) {
            return ",|:";
        }
        return String.join("|", quoted);
    }
}


