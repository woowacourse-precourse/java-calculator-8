package calculator.domain;

import static java.util.Collections.replaceAll;
import static java.util.stream.Collectors.toList;

import calculator.exception.BlankSeparatorException;
import calculator.exception.EmptyInputException;
import calculator.exception.ErrorCode;
import calculator.exception.NullCalculatorException;
import calculator.exception.PositiveNumberException;
import calculator.exception.SpecialTextException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PlusCalculator {
    private final String separator;
    private final String customSeparator;
    private final String mixType;

    public PlusCalculator(String separator, String customSeparator, String mixType) {
        this.separator = separator;
        this.customSeparator = customSeparator;
        this.mixType = mixType;
    }

    public String takeSeparator() {
        return separator;
    }

    public String takeCustomSeparator() {
        return customSeparator;
    }

    public String takeMixType() {
        return mixType;
    }
    public String takeAll() {
        return takeSeparator() + takeCustomSeparator() + takeMixType();
    }

    public int calculateOfSimple(String input) {
        String normalText = realizeCalculatorBetweenThreeStyles(input);
        String[] simpleTokens = normalText.split("[+]");
        return Arrays.stream(simpleTokens)
                .mapToInt(Integer::parseInt)
                .sum();
    }

    public String realizeCalculatorBetweenThreeStyles(String input) {

        if (input == null || input.isBlank()) {
            return "0";
        }
        input = input.replace("\\n", "\n");

        String[] tokens = input.split("[,:;\\n]");
        return Arrays.stream(tokens)
                .filter(token -> !token.isBlank())
                .collect(Collectors.joining("+"));
    }

    public String changeToPlusSign(String input) {
        if (input == null || input.isBlank()) {
            return "0";
        }
        input = input.replace("\\n", "\n");

        return Arrays.stream(input.split("[,:;\\n]"))
                .filter(token -> !token.isBlank())
                .collect(Collectors.joining("+"));

    }


    public void validateSpecialText(PlusCalculator plusCalculator) {
        List<String> candidates = List.of(
                plusCalculator.takeSeparator(),
                plusCalculator.takeCustomSeparator(),
                plusCalculator.takeMixType()
        );

        boolean hasInvalid = candidates.stream()
                .anyMatch(text -> text != null && text.matches("\\d+"));

        if (hasInvalid) {
            throw new SpecialTextException(ErrorCode.INVALID_SEPARATOR);
        }
    }

    public void validatePositiveNumberException(int number) {
        if (number <= 0) {
            throw new PositiveNumberException(ErrorCode.NEGATIVE_NUMBER);
        }
    }

    public void validateNullCalculatorException(PlusCalculator plusCalculator) {
        if (plusCalculator == null ||
                plusCalculator.takeSeparator() == null ||
                plusCalculator.takeCustomSeparator() == null ||
                plusCalculator.takeMixType() == null) {
            throw new NullCalculatorException(ErrorCode.NULL_CALCULATOR);
        }
    }

    public void validateEmptyInputException(PlusCalculator plusCalculator) {
        List<String> threeStyles = List.of(
                plusCalculator.takeSeparator(),
                plusCalculator.takeCustomSeparator(),
                plusCalculator.takeMixType()
        );

        boolean checkEmpty = threeStyles.stream()
                .anyMatch(empty -> empty == null || empty.isEmpty());

        if (checkEmpty) {
            throw new EmptyInputException(ErrorCode.EMPTY_INPUT);
        }
    }

    public void validateBlankSeparatorException(PlusCalculator plusCalculator) {
        List<String> threeTypes = List.of(
                plusCalculator.takeSeparator(),
                plusCalculator.takeCustomSeparator(),
                plusCalculator.takeMixType()
        );
        boolean checkInvalid = threeTypes.stream()
                .anyMatch(empty -> empty == null || empty.isBlank());

        if (checkInvalid) {
            throw new BlankSeparatorException(ErrorCode.BLANK_SEPARATOR);
        }
    }
}
