package calculator.model;

// 수학적 표현식
public final class Expression {
    
    // 구분자 정보를 관리하는 객체 (기본 구분자 또는 커스텀 구분자)
    private final Delimiters delimiters;
    
    // 숫자 토큰들을 관리하는 객체
    private final Tokens tokens;
    
    // 입력 문자열을 분석하여 구분자 정보를 추출하고 숫자 토큰들을 파싱
    private Expression(String input) {
        // 1. 구분자 정보 추출 (기본 구분자 또는 커스텀 구분자)
        this.delimiters = Delimiters.from(input);
        
        // 2. 커스텀 구분자 헤더 제거
        String body = delimiters.stripHeader(input);
        
        // 3. 숫자 토큰들로 파싱
        this.tokens = Tokens.from(body, delimiters.regex());
    }
    
    // 안전한 객체 생성을 보장하는 정적 팩토리 메서드(null 입력 방어)
    public static Expression from(String input) {
        if (input == null) {
            return new Expression("");
        }
        return new Expression(input);
    }
    
    // 파싱된 숫자들의 합을 계산 
    public int sum() {
        return tokens.sum();
    }
}
