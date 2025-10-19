package calculator;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class Numbers {
    private final List<BigInteger> numbers;

    private Numbers(List<BigInteger> numbers) {
        for (BigInteger number : numbers) {
            validateNumber(number);
        }
        this.numbers = List.copyOf(numbers);
    }

    public static Numbers of(List<String> tokens) {
        List<BigInteger> numbers = new ArrayList<>();

        for (String token : tokens) {
            BigInteger newNumber = parseTokenToBigInteger(token);
            validateNumber(newNumber);
            numbers.add(newNumber);
        }

        return new Numbers(numbers);
    }

    private static BigInteger parseTokenToBigInteger(String token) {
        try {
            return new BigInteger(token);
        } catch (NumberFormatException e) {
            String message = "숫자는 양의 정수만 입력할 수 있습니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private static void validateNumber(BigInteger number) {
        if (!isPositiveInteger(number)) {
            String message = "숫자는 양의 정수만 입력할 수 있습니다.";
            throw new IllegalArgumentException(message);
        }
    }

    private static boolean isPositiveInteger(BigInteger number) {
        int bigIntegerPositiveIntegerSign = 1;
        return number.signum() == bigIntegerPositiveIntegerSign;
    }

    public List<BigInteger> values() {
        return numbers;
    }

    public BigInteger sum() {
        BigInteger result = BigInteger.ZERO;
        for (BigInteger number : numbers) {
            result = result.add(number);
        }
        return result;
    }
}
