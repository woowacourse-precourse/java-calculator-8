package calculator;
// 숫자의 유효성을 검증하는 클래스
public class NumberValidator {
    // 양수인지 검증
    public void validate(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
        }
    }
}
