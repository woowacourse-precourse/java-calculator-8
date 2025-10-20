package calculator.domain;

public final class PositiveNumber {
    private final int value;
    
    public PositiveNumber(String input) {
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
        
        this.value = Integer.parseInt(trimmed);
    }
    
    public PositiveNumber(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
        }
        this.value = value;
    }
    
    public int value() {
        return value;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PositiveNumber that = (PositiveNumber) obj;
        return value == that.value;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }
}
