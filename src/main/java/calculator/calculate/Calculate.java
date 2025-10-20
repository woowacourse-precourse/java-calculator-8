package calculator.calculate;

import java.math.BigInteger;
import java.util.List;

public class Calculate {

    public static BigInteger sum(List<BigInteger> numbers) {
        return numbers.stream()
                .reduce(BigInteger.ZERO, BigInteger::add);
    }
}
