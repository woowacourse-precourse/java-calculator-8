package calculator;

import java.math.BigInteger;
import java.util.List;

public class Calculator {
    private final Parser parser = new Parser();

    public BigInteger add(String input) {
        if (input == null) return BigInteger.ZERO;

        String s = input.trim();
        if (s.isEmpty()) return BigInteger.ZERO;

        List<String> tokens = parser.parseDefault(s);

        BigInteger sum = BigInteger.ZERO;
        for (String t : tokens) {
            String token = t.trim();
            if (token.isEmpty()) {
                token = "0";
            }
            sum = sum.add(new BigInteger(token));
        }
        return sum;
    }
}
