package calculator;

public class Calculator {

    public int add(String text) {
        String[] numberTokens = text.split("[,:]");

        return sum(numberTokens);
    }

    private int sum(String[] numberTokens) {
        int total = 0;

        for (String token : numberTokens) {
            if (token.isEmpty()) continue;
            int number = Integer.parseInt(token);
            total += number;
        }

        return total;
    }

}