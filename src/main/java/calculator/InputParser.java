package calculator;
// 원본 InputParser 클래스는 calculator 패키지에 속해 있습니다.

final class InputParser {
    // 생성자를 private으로 막아서, 외부에서 객체를 생성하지 못하게 합니다.
    // 유틸리티 성격의 클래스이므로 모든 메서드는 static으로만 호출하게 설계되어 있습니다.
    private InputParser() {
    }

    // 문자열 입력을 분석하여, 커스텀 구분자와 실제 숫자 본문(body)을 분리합니다.
    static ParsedInput parse(String input) {
        // 입력이 null이거나 비어있는 경우, 기본 구분자가 없고 본문이 빈 문자열인 ParsedInput 반환
        if (input == null || input.isEmpty()) {
            return new ParsedInput(null, "");
        }

        // 입력이 ‘//’로 시작하면 커스텀 구분자가 지정된 형식임을 의미
        if (input.startsWith("//")) {
            // 실제 줄바꿈 문자(\n)와 문자열로서의 "\\n"의 위치를 각각 찾음
            int newlineIndex = input.indexOf('\n'); // 실제 줄바꿈(char) 존재 여부
            int escapedNewlineIndex = input.indexOf("\\n"); // 문자열 "\\n" 존재 여부

            int headerEndIndex; // 커스텀 구분자 정의부의 끝 인덱스
            int markerLength;   // 줄바꿈 표시 길이 (\n은 1, \\n은 2)

            // 상황1: 실제 줄바꿈(\n)이 먼저 나타난 경우
            if (newlineIndex >= 0 && (escapedNewlineIndex < 0 || newlineIndex < escapedNewlineIndex)) {
                headerEndIndex = newlineIndex;
                markerLength = 1;
            }
            // 상황2: 문자열로서의 "\\n"이 있는 경우
            else if (escapedNewlineIndex >= 0) {
                headerEndIndex = escapedNewlineIndex;
                markerLength = 2; // "\\n" 문자열의 길이
            }
            // 둘 다 없으면 형식이 잘못된 입력
            else {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }

            // ‘//’ 바로 뒤에 구분자 문자가 빠진 경우 (예: “//\n1,2,3”) → 유효하지 않은 입력
            if (headerEndIndex <= 2) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }

            // ‘//’ 이후부터 줄바꿈 직전까지가 커스텀 구분자 부분
            String delimiter = input.substring(2, headerEndIndex);

            // 구분자가 여러 문자라면 허용하지 않음 (1글자만 가능)
            if (delimiter.length() != 1) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }

            // 줄바꿈(실제 또는 문자열) 이후의 나머지 부분이 덧셈 대상 본문
            String body = input.substring(headerEndIndex + markerLength);

            // 커스텀 구분자(한 글자)와 본문을 함께 저장하여 반환
            return new ParsedInput(delimiter.charAt(0), body);
        }

        // ‘//’로 시작하지 않으면 기본 구분자(없음)와 전체 입력을 본문으로 반환
        return new ParsedInput(null, input);
    }

    // 내부 정적 클래스: 파싱된 입력을 간단히 묶어서 보관
    static final class ParsedInput {
        final Character customDelimiter; // 커스텀 구분자 (없으면 null)
        final String body;                // 실제 계산에 사용할 문자열 본문

        // 생성자: 구분자와 본문을 받아 필드에 저장
        ParsedInput(Character customDelimiter, String body) {
            this.customDelimiter = customDelimiter;
            this.body = body;
        }
    }
}
