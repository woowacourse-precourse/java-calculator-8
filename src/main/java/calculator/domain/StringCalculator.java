package calculator.domain;

public class StringCalculator {

    private static final String DEFAULT_DELIMITER_REGEX = "[,:]";

    public static int add(String txt) {
        if (txt == null || txt.isEmpty()) return 0;

        String[] numAsString = txt.split(DEFAULT_DELIMITER_REGEX);
        int sum = 0;

        for (String numStr : numAsString) {
            try {
                int num = Integer.parseInt(numStr);
                sum += num;
            } catch (NumberFormatException e) {
                // TODO 예외 처리
                throw new IllegalArgumentException("유효하지 않은 숫자 형식입니다: " + numStr);
            }
        }

        return sum;
    }

}
