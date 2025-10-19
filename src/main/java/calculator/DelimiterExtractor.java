package calculator;

/**
 * 구분자(Delimiter) 추출기
 */
public final class DelimiterExtractor
{

    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final char NEWLINE_CHAR = '\n';
    private static final String NEWLINE_ESCAPED = "\\n";

    public DelimiterExtractor() {}


    /**
     * 문자열에서, Delimiter 선언을 인식하고,
     * 파싱해 그 결과를 반환하는 메서드
     * @param input 전체 수식 문자열 (예: "//;\n1;2;3" 또는 "1,2:3")
     * @return DelimiterExtractionResult DTO, 구분자와 본문 식
     * @throws IllegalArgumentException 형식이 잘못된 입력일 경우
     */
    public static DelimiterExtractionResult extract(String input)
    {
        // 입력 유효성 검사
        if (input == null || input.isBlank()) {
            // 빈 문자열일 경우, 기본 Delimiter 와 빈 수식
            return new DelimiterExtractionResult(Delimiter.ofDefault(), "");
        }

        // Custom Delimiter 선언 검사
        if(! input.startsWith(CUSTOM_DELIMITER_PREFIX))
        {
            // Custom Delimiter 선언이 없을 경우, 기본 Delimiter 와 전체 수식
            return new DelimiterExtractionResult(Delimiter.ofDefault(), input);
        }

        // Custom Delimiter 선언 있을 경우, 파싱 진행
        int idxCharNewline = input.indexOf(NEWLINE_CHAR);
        int idxEscapedNewline = input.indexOf(NEWLINE_ESCAPED);

        // CUSTOM DELIMITER_SUFFIX 가 없는 경우
        int sepIdx = idxCharNewline;
        int sepLen = 1;
        if (idxEscapedNewline != -1 && (sepIdx == -1 || idxEscapedNewline < sepIdx)) {
            sepIdx = idxEscapedNewline;
            sepLen = NEWLINE_ESCAPED.length();
        }
        if (sepIdx == -1) {
            throw new IllegalArgumentException("잘못된 구분자 선언입니다.");
        }

        // Custom Delimiter 추출
        String customDelimiter = input.substring(CUSTOM_DELIMITER_PREFIX.length(), sepIdx);
        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("잘못된 구분자 선언입니다.");
        }

        // 본문 수식 추출
        String expression = input.substring(sepIdx + sepLen);
        return new DelimiterExtractionResult(Delimiter.withCustom(customDelimiter), expression);


    }


}
