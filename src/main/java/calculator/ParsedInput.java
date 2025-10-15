package calculator;

/**
 * 구분자 파싱 결과를 담는 불변 객체
 * 
 * 구분자와 숫자 문자열을 분리하여 저장한다.
 */
public class ParsedInput {
    private final String delimiter;
    private final String numbers;
    
    /**
     * 파싱 결과 객체를 생성한다.
     * 
     * @param delimiter 정규식 패턴 형태의 구분자
     * @param numbers 숫자 문자열
     */
    public ParsedInput(String delimiter, String numbers) {
        this.delimiter = delimiter;
        this.numbers = numbers;
    }
    
    /**
     * 구분자 패턴을 반환한다.
     * 
     * @return 정규식 형태의 구분자 패턴
     */
    public String getDelimiter() {
        return delimiter;
    }
    
    /**
     * 숫자 문자열을 반환한다.
     * 
     * @return 구분자로 분리될 숫자 문자열
     */
    public String getNumbers() {
        return numbers;
    }
}