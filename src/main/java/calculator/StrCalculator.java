package calculator;

public class StrCalculator {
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
    public static String integrateDelimiters(String bodyStr, char customDelimiter) {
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
        String integrated = integrateDelimiters(bodyStr, customDelimiter);
        // 빈 문자열이면 빈 배열 리턴
        if (integrated.isEmpty()) {
            return new String[0];
        }
        return integrated.split(",", -1);
    }

    // 기능3 - 합산
    public static int sumNumbers(String[] tokens) {
        // 빈 배열이면 0
        if (tokens.length == 0) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            // 빈 항목이면 예외 처리
            if (token.isEmpty()) {
                throw new IllegalArgumentException();
            }
            // 숫자 형식 검증 -> 숫자만 허용
            for (int j = 0; j < token.length(); j++) {
                if (!Character.isDigit(token.charAt(j))) {
                    throw new IllegalArgumentException();
                }
            }
            // 정수형으로 변환
            int num = Integer.parseInt(token);

            // 0 또는 음수면 예외 처리
            if (num <= 0) {
                throw new IllegalArgumentException();
            }
            total += num;
        }
        return total;
    }
}
