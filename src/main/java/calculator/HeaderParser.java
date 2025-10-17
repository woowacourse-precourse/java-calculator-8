package calculator;

public final class HeaderParser {
    private static final String NL = "\\n";

    public Result parse(String input) {
        if (input == null || input.isEmpty()) {
            return new Result(new DelimiterSet(), "");
        }

        DelimiterSet delimiters = new DelimiterSet();
        String numbers = input;

        // 입력 맨 앞의 //{구분자}\n 패턴을 반복적으로 파싱
        while (numbers.startsWith("//")) {
            int pos = numbers.indexOf(NL);
            if (pos < 0) {
                throw new IllegalArgumentException("\\n 이 없습니다. (문자 그대로 입력해야 함)");
            }
            String header = numbers.substring(2, pos);
            delimiters.add(header);               // 빈/숫자-only 검증 포함
            numbers = numbers.substring(pos + NL.length());
        }
        return new Result(delimiters, numbers);
    }

    public record Result(DelimiterSet delimiters, String body) {
    }
}
