package calculator;

public class strCalculator {
    // 기능1 - 커스텀 구분자 파싱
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

    // 기능2 - 숫자 토큰 분리
    public static String intergrateDelimiters(String bodyStr, char customDelimiter) {
        // 빈 문자열이면 종료
        if (bodyStr.isEmpty()) {
            return bodyStr;
        }
        // 기본 구분자 ";"을 ","로 치환
        String integrated = bodyStr.replace(":", ",");
        // 커스텀 구분자가 있으면 ","로 치환
        if (customDelimiter != 0) {
            integrated = integrated.replace(String.valueOf(customDelimiter), ",");
        }
        return integrated;
    }

    // ","으로 분리
    public static String[] splitNumbers(String bodyStr, char customDelimiter) {
        // 구분자 통합
        String integrated = intergrateDelimiters(bodyStr, customDelimiter);
        // 빈 문자열이면 빈 배열 리턴
        if (integrated.isEmpty()) {
            return new String[0];
        }
        return integrated.split(",", -1);
    }
}
