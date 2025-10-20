package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import static calculator.CustomSeparatorHandler.*;

public class OperandExtractor {
    private static final String OPERAND_PATTERN = "^-?\\d+$";

    private static String separator = ",|;";

    public static List<Integer> extractOperand (String input) {
        if(hasCustomSeparator(input)) {
            String customSeparator = getCustomSeparator(input);
            addCustomSeparator(customSeparator);
            input = removeCustomSeparatorPattern(input, customSeparator);
        }

        validateOperands(input);
        return splitOperandsAndConvertToInteger(input);
    }


    private static void addCustomSeparator(String customSeparator) {
        separator += "|" + customSeparator;
    }


    private static void validateOperands(String operands) {
        String operandSequencePattern = "^-?\\d+((" + separator + ")-?\\d+)*$";
        Pattern pattern = Pattern.compile(operandSequencePattern);

        if(!pattern.matcher(operands).matches())
            throw new IllegalArgumentException("구분자 앞 뒤로 숫자가 있지 않거나 피연산자가 숫자가 아닙니다");
    }

    private static List<Integer> splitOperandsAndConvertToInteger(String input) {
        String[] operands = input.split(separator);
        return Arrays.stream(operands)
                .map(Integer::parseInt)
                .toList();
    }

}
