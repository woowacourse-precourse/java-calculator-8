package calculator.model;

import java.util.List;

public class CustomSeparatorFactory implements SeparatorFactory {
    private final List<Character> customValues;

    private CustomSeparatorFactory(List<Character> customValues) {
        this.customValues = customValues;
    }

    public static CustomSeparatorFactory from(CalculatorValue value) {
        if (!value.hasCustomSeparatorPart()) {
            return new CustomSeparatorFactory(List.of());
        }
        List<Character> customSeparatorValues = extractCustomSeparatorValues(value);
        return new CustomSeparatorFactory(customSeparatorValues);
    }

    private static List<Character> extractCustomSeparatorValues(CalculatorValue value) {
        return value.getCustomSeparatorPart()
                .chars()
                .mapToObj(c -> (char) c)
                .toList();
    }

    @Override
    public List<Separator> create() {
        return customValues.stream()
                .map(Separator::new)
                .toList();
    }
}
