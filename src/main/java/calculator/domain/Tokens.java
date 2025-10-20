package calculator.domain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class Tokens {
    private final List<PositiveNumber> numbers;
    
    private Tokens(List<PositiveNumber> numbers) {
        this.numbers = numbers;
    }
    
    public static Tokens from(String input, String delimiterRegex) {
        if (input == null || input.trim().isEmpty()) {
            return new Tokens(List.of());
        }
        
        String[] tokens = input.split(delimiterRegex);
        List<PositiveNumber> numbers = Arrays.stream(tokens)
            .map(String::trim)
            .filter(token -> !token.isEmpty())
            .map(PositiveNumber::new)
            .collect(Collectors.toList());
            
        return new Tokens(numbers);
    }
    
    public int sum() {
        return numbers.stream()
            .mapToInt(PositiveNumber::value)
            .sum();
    }
    
    public List<PositiveNumber> getNumbers() {
        return List.copyOf(numbers);
    }
}
