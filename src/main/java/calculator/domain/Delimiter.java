package calculator.domain;

public class Delimiter {
    public static String extract(String input) {
        // 커스텀 구분자
        if (input.startsWith("//")) {
            // "\n" (문자 두 개) 기준으로 자르기
            int delimiterEndIndex = input.indexOf("\\n");
            if (delimiterEndIndex < 3) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }
            return input.substring(2, delimiterEndIndex);
        }

        // 기본 구분자
        return ",:";
    }
}