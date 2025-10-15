package calculator;

/**
 * 숫자 문자열의 유효성을 검증하는 검증기
 * 
 * 형식 검증, 파싱, 범위 검증을 수행하여 양수만 허용한다.
 */
public class NumberValidator {
    
    /**
     * 숫자 문자열을 검증하고 정수로 변환한다.
     * 
     * @param number 검증할 숫자 문자열
     * @return 변환된 정수
     * @throws IllegalArgumentException 검증 실패 시
     */
    public int validate(String number) {
        validateFormat(number);
        int num = parseInt(number);
        validateRange(num);
        return num;
    }
    
    private void validateFormat(String number) {
        if (number.contains(" ")) {
            throw new IllegalArgumentException("공백은 허용되지 않습니다: " + number);
        }
    }
    
    private int parseInt(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자입니다: " + number);
        }
    }
    
    private void validateRange(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
        }
        if (num == 0) {
            throw new IllegalArgumentException("0은 허용되지 않습니다. 양수만 입력해주세요.");
        }
    }
}