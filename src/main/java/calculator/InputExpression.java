package calculator;

public class InputExpression {
    private final String value;

    public InputExpression(String value) {
        this.value = value;
        validateCustomHeaderIfNeeded();
    }

    public boolean startsWithCustomDelimiterSyntax() {
        return this.value.startsWith("//");
    }

    public String extractBody() {
        // 커스텀 구분자가 없는 경우는 입력된 문자열 그대로 반환
        if (!startsWithCustomDelimiterSyntax()) {
            return this.value;
        }
        // "\n"의 위치를 찾아 인덱스 반환
        int newlineIndex = this.value.indexOf("\\n");
        int skip = 2;
        // "\n"의 문자 길이 2칸을 스킵한 뒤의 값을 문자열로 return
        return this.value.substring(newlineIndex + skip);
    }

    public String extractCustomHeader() {
        if (!startsWithCustomDelimiterSyntax()) {
            return "";
        }
        int newlineIndex = this.value.indexOf('\n');
        if (newlineIndex < 0) {
            newlineIndex = this.value.indexOf("\\n");
        }
        return this.value.substring(2, Math.max(2, newlineIndex));
    }

    private void validateCustomHeaderIfNeeded() {
        // "//"으로 문자열이 시작하는지 확인
        if (!startsWithCustomDelimiterSyntax()) {
            return;
        }
        boolean hasEscapedNewline = this.value.contains("\\n");
        // "\n" 문자열이 "//"다음에 없는 경우 에러 발생
        if (!hasEscapedNewline) {
            throw new IllegalArgumentException("커스텀 구분자 형식은 //와 \\n이 필요합니다.");
        }

        // 커스텀 문자열 분리
        String header = extractCustomHeader();
        for (int i = 0; i < header.length(); i++) {
            char ch = header.charAt(i);
            // 커스텀 문자열 내에 숫자가 있으면 에러 발생
            illegalDigit(ch);
        }
    }

    private void illegalDigit(char ch){
        if (Character.isDigit(ch)) {
            throw new IllegalArgumentException("커스텀 구분자 선언부에 숫자가 포함될 수 없습니다.");
        }
    }
}


