package calculator;

import java.math.BigInteger;

public class Calculator {
    private BigInteger calc(Numbers numbers) {
        BigInteger total = BigInteger.ZERO;
        for (BigInteger n : numbers.values()) {
            total = total.add(n);
        }
        return total;
    }

    public BigInteger operate(Numbers numbers) {//
        return calc(numbers);
    }
}
