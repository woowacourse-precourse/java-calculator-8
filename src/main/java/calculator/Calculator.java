package calculator;

public class Calculator {
    public int calculate(String userInput) {
        int result = -1;
        // 받은 입력에서 null 검증하기
        validateNull(userInput);
        if (userInput.isBlank()) {
            return 0;
        }

        // 받은 입력에서 커스텀 구분자를 구분하기

        // 문자열 구분자로 분리하는 기능

        // 분리한 배열에서 수를 추출하는 기능

        // 추출한 수를 합하여 결과를 계산하는 기능
        return result;
    }

    private void validateNull(String userInput) {
        if (userInput.equals(null)) {
            throw new IllegalArgumentException("null은 입력할 수 없습니다.");
        }
    }
}
