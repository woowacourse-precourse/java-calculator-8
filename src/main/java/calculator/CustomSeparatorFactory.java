package calculator;

import java.util.List;

public class CustomSeparatorFactory implements SeparatorFactory {
    private static final String CUSTOM_SEPARATOR_PREFIX = "//";
    private static final String CUSTOM_SEPARATOR_SUFFIX = "\\n";

    private final List<Character> customValues;

    private CustomSeparatorFactory(List<Character> customValues) {
        this.customValues = customValues;
    }

    public static CustomSeparatorFactory from(String value) {
        if (!hasCustomSeparatorPart(value)) {
            return new CustomSeparatorFactory(List.of());
        }
        List<Character> customSeparatorValues = extractCustomSeparatorValues(value);
        return new CustomSeparatorFactory(customSeparatorValues);
    }

    private static List<Character> extractCustomSeparatorValues(String value) {
        int beginIndex = value.indexOf(CUSTOM_SEPARATOR_PREFIX) + CUSTOM_SEPARATOR_PREFIX.length();
        int endIndex = value.indexOf(CUSTOM_SEPARATOR_SUFFIX);
        return value.substring(beginIndex, endIndex)
                .chars()
                .mapToObj(c -> (char) c)
                .toList();
    }

    private static boolean hasCustomSeparatorPart(String value) {
        return value.startsWith(CUSTOM_SEPARATOR_PREFIX) &&
                value.contains(CUSTOM_SEPARATOR_SUFFIX);
    }

    @Override
    public List<Separator> create() {
        return customValues.stream()
                .map(Separator::new)
                .toList();
    }
}
