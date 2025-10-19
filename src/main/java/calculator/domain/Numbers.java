package calculator.domain;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Numbers {
    private final List<Number> numbers;

    public Numbers(List<Number> numbers) {
        this.numbers = numbers;
    }

    public static Numbers from(String input) {
        if (input == null || input.isEmpty()) {
            return new Numbers(List.of(Number.from(input)));
        }


        String delimiter = "[,:]";

        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n");
            delimiter += "|" + Pattern.quote(input.substring(2, newlineIndex));
            input = input.substring(newlineIndex + 2);
        }

        return new Numbers(
                Arrays.stream(input.split(delimiter))
                        .map(Number::from)
                        .collect(Collectors.toList())
        );
    }

    public int calculate() {
        return numbers.stream()
                .mapToInt(Number::getNumber)
                .sum();
    }

}
