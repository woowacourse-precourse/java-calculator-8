package calculator;

import java.util.regex.Pattern;

public class StringCalculator {

    // 문자열을 받아 숫자들의 합을 계산하는 진입 메서드
    public int add(String input) {
        if (input == null)
            return 0;

        String s = input.trim();
        if (s.isEmpty())
            return 0; // 공백이 있어도 0

        // 정규화 + 리터럴 \n
        String trimmed = input.trim();
        String delimiterPattern = "[,:]"; // 기본 구분자

        if (trimmed.startsWith("//")) { // 커스텀 구분자 형식 //로 시작
            int start = trimmed.indexOf("//"); // 일반적으론 0
            int end = trimmed.indexOf("\\n", start + 2);
            if (end < 0)
                end = trimmed.indexOf('\n', start + 2); // 리터럴 변환/정규화 후 실제 개행 기준

            if (start != 0 || end <= 2) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
            }

            String custom = trimmed.substring(start + 2, end).trim();

            if (custom.length() != 1) {
                throw new IllegalArgumentException("구분자는 한 글자여야 합니다.");
            }

            // Pattern.quote()로 커스텀 구분자 정규식 안전하게 조합
            delimiterPattern = Pattern.quote(custom) + "|[,:]";

            // 숫자 영역 추출
            // 리터럴 \n이면 +2, 실제 개행이면 +1 → 둘 다 커버하려면 다음처럼 처리
            int bodyStart = (trimmed.startsWith("//", 0) && trimmed.indexOf("\\n", 2) == end) ? end + 2 : end + 1;
            trimmed = trimmed.substring(bodyStart).trim();
        }

        // 분리 및 합산
        String[] tokens = trimmed.split(delimiterPattern, -1);
        int sum = 0;

        for (String raw : tokens) {
            String t = raw.trim();
            if (t.isEmpty()) {
                throw new IllegalArgumentException("빈 숫자가 존재합니다.");
            }
            // if (t.isEmpty()) {
            // continue; // 빈 문자열은 무시
            // }
            ensureDigits(t);
            int n = Integer.parseInt(t);
            if (n <= 0) {
                throw new IllegalArgumentException("0 또는 음수는 입력할 수 없습니다: " + t); // 양수만 허용
            }
            sum += n;
        }
        return sum;
    }

    private void ensureDigits(String t) {
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("숫자가 아닌 문자가 포함되어 있습니다: " + t);
            }
        }
    }
}
