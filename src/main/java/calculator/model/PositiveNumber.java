package calculator.model;

// 양수를 나타내는 값 객체 
public final class PositiveNumber {
    // 실제 값
    private final int value;
    
    // 입력 문자열을 파싱하고 유효성을 검증한 후 내부 값을 설정
    private PositiveNumber(String input) {
        this.value = parseAndValidate(input);
    }
    
    // 문자열로부터 PositiveNumber 객체를 생성하는 정적 팩토리 메서드
    public static PositiveNumber from(String input) {
        return new PositiveNumber(input);
    }
    
    // 입력 문자열을 파싱하고 유효성을 검증 
    private int parseAndValidate(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("유효하지 않은 입력입니다.");
        }
        
        String trimmed = input.trim();
        if (!trimmed.matches("\\d+")) {
            if (trimmed.matches("-\\d+")) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + trimmed);
            }
            throw new IllegalArgumentException("유효하지 않은 입력입니다.");
        }
        
        return Integer.parseInt(trimmed);
    }
    
    // 내부 숫자 값을 반환
    public int value() {
        return value;
    }
    
    // 값 객체 비교
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PositiveNumber that = (PositiveNumber) obj;
        return value == that.value;
    }
    
    // 값 객체의 해시 코드를 반환 
    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }
}
