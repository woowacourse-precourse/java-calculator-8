package calculator.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Separators {

    private final List<Separator> separators;

    public Separators(List<Separator> separators) {
        this.separators = separators;
    }

    public static Separators from(CalculatorValue value) {
        List<SeparatorFactory> factories = new ArrayList<>();
        factories.add(new DefaultSeparatorFactory());
        factories.add(CustomSeparatorFactory.from(value));
        List<Separator> separators = mapToSeparators(factories);
        return new Separators(separators);
    }

    private static List<Separator> mapToSeparators(List<SeparatorFactory> separatorFactories) {
        return separatorFactories.stream()
                .map(SeparatorFactory::create)
                .flatMap(Collection::stream)
                .toList();
    }

    public List<String> separate(CalculatorValue value) {
        String numberPart = value.getNumberPart();
        String separatorRegex = createSeparatorRegex();
        String[] numbers = numberPart.split(separatorRegex);
        return Arrays.asList(numbers);
    }

    private String createSeparatorRegex() {
        String separatorRegex = separators.stream()
                .map(Separator::getStringValue)
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
        Pattern separatorPattern = Pattern.compile(separatorRegex);
        return separatorPattern.pattern();
    }
}
