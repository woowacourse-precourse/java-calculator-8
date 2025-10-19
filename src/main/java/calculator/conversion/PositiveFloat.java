package calculator.conversion;

/**
 * 양의 실수를 표현하는 클래스
 * 생성 시 validation 수행 (빈 값, 음수 체크)
 */
public class PositiveFloat {
    private final double value;

    public PositiveFloat(String str) {
        if (str == null || str.isBlank()) {
            throw new IllegalArgumentException("빈 토큰은 허용되지 않습니다");
        }
        
        try {
            this.value = Double.parseDouble(str.trim());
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

}

