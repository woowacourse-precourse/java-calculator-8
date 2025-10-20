package calculator;

public class strCalculator {
    public static char setCustomDelimiter(String str) {
        // 빈 문자열이면 종료
        if (str.isEmpty()) {
            return 0;
        }
        // 커스텀 구분자 초기화
        char customDelimiter = 0;

        // "//" 다음 글자를 커스텀 구분자로 할당
        if (str.startsWith("//")) {
            if (str.length() < 4) {
                throw new IllegalArgumentException();
            }
            customDelimiter = str.charAt(2);
        }
        return customDelimiter;
    }
}
