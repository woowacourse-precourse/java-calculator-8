package calculator.parser;

public interface Parser {
    /**
     * 문자열 계산기에서 입력 문자열을 숫자 배열로 변환하기 위한 공통 인터페이스입니다.
     * 입력 문자열을 파싱하여, 정수 배열로 변환합니다 <p>
     *
     *
     * </p> 이 인터페이스는 새로운 구분자 규칙이 추가되더라도
     *   {@code InputTypeDecider} 의 코드 수정을 최소화하기 위해 사용됩니다.
     */
    int[] parse(String input);

}
