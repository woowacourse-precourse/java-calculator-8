package calculator.domain.model;

public class Calculator {

    private final int value;

    private Calculator(int value) {
        this.value = value;
    }

    public static Calculator create() {
        return new Calculator(0);
    }

    public int getValue() {
        return this.value;
    }

    public Calculator sum(String value) {
        // num 변수 선언
        int num;

        // 초기화 단계는 예외 처리 구성
        try {
            num = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 타입 파싱 중 오류가 발생했습니다.");
        }

        // 더한 값으로 새로운 인스턴스를 생성해 반환
        int newResult = this.value + num;
        return new Calculator(newResult);
    }

}
