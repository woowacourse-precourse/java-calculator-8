package calculator.domain;

public final class Validator {

    private Validator() {};

    public static int[] parseAndValidate(String[] tokens) {
        if (tokens.length == 0) {
            return new int[0];
        }

        int[] numbers = new int[tokens.length];

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i].trim();

            if (token.isEmpty()) {
                throw new IllegalArgumentException("빈 토큰은 허용되지 않습니다.");
            }

            int number = Integer.parseInt(token);
            
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }

            numbers[i] = number;
        }
        return numbers;
    }
    
}
