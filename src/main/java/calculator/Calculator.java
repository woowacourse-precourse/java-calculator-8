package calculator;

public class Calculator {

    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // TODO: 구분자 처리 로직 추가 예정

        return Integer.parseInt(input);
    }

}
