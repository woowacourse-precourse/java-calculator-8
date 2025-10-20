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
            numbers.add(newNumber);
        }

        return new Numbers(numbers);
    }

    private static BigInteger parseTokenToBigInteger(String token) {
        if (token.isEmpty()) {
            String message = "구분자를 올바르게 입력해주세요.";
            throw new IllegalArgumentException(message);
        }
        try {
            return new BigInteger(token);
        } catch (NumberFormatException e) {
            String message = "숫자가 아닙니다. 양의 정수를 입력해주세요.";
            throw new IllegalArgumentException(message);
        }
    }

    private static void validateNumber(BigInteger number) {
        if (!isPositiveInteger(number)) {
            String message = "숫자는 0보다 큰 양의 정수를 입력해주세요.";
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
