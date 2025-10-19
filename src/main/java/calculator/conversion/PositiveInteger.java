package calculator.conversion;

//양의 정수를 나타내는 값 객체 클래스, 유효성까지 검증
public class PositiveInteger {
    private final int value;
    
    public PositiveInteger(String str) {
        if (str == null || str.isBlank()) {
            throw new IllegalArgumentException("빈 토큰은 허용되지 않습니다");
        }
        
        try {
            this.value = Integer.parseInt(str.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형식이 올바르지 않습니다: " + str);
        }
        
        if (value < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
        }
    }
    
    public double toDouble() {
        return value;
    }
    
    public int toInt() {
        return value;
    }
}

