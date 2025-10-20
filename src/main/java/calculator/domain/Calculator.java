package calculator.domain;

import java.math.BigInteger;
import java.util.List;

public class Calculator {

    public BigInteger sum(List<BigInteger> numbers) {
        BigInteger total = BigInteger.ZERO;

        for (BigInteger number : numbers) {
            total = total.add(number);
        }

        return total;
    }
}
