package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import static calculator.CustomSeparatorHandler.*;

public class OperandExtractor {
    private static final String OPERAND_PATTERN = "^-?\\d+$";

    private static String separator = ",|:";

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

    //연속된 구분자는 올 수 없으며, 구분자의 앞 뒤로는 반드시 숫자가 와야한다. 또한 올바르지 않은 입력에 대해서 검증한다
    private static void validateOperands(String operands) {
        String operandSequencePattern = "^-?\\d+((" + separator + ")-?\\d+)*$";
        Pattern pattern = Pattern.compile(operandSequencePattern);

        if(!pattern.matcher(operands).matches())
            throw new IllegalArgumentException("올바른 피연산자 형태가 아닙니다.");
    }

    private static List<Integer> splitOperandsAndConvertToInteger(String input) {
        String[] operands = input.split(separator);
        return Arrays.stream(operands)
                .map(Integer::parseInt)
                .toList();
    }

}
