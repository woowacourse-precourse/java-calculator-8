package calculator;

import java.math.BigInteger;
import java.util.List;

public class Calculator {
    private final Parser parser = new Parser();

    public BigInteger add(String input) {
        if (input == null) return BigInteger.ZERO;

        String s = input.trim();
        if (s.isEmpty()) return BigInteger.ZERO;

        List<String> tokens = parser.parse(s);

        BigInteger sum = BigInteger.ZERO;
        for (String raw : tokens) {
            String token = raw.trim();

            if (token.isEmpty()) throw new IllegalArgumentException();
            if (token.charAt(0) == '-') throw new IllegalArgumentException();
            if (!isDigits(token)) throw new IllegalArgumentException();

            sum = sum.add(new BigInteger(token));
        }
        return sum;
    }

    private boolean isDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }
}