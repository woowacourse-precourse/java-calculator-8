package calculator.model;


public class Calculator {

    private Validator validator;
    private String expression;
    private final String COMMA = ",";
    private final String COLON = ":";
    static final String PREFIX = "//";
    static final String SUFFIX = "\\n";
    private String CUSTOM_DELIMITER = null;

    public Calculator() {
        validator = new Validator();
    }

    public int calculate(String input) {
        this.expression = input;

        validator.validateCustomDelimiter(expression);
        handleCustomDelimiter();
        String[] splits = splitExpression();
        validator.validatePositiveNumber(splits);

        int[] convertedNums = convertToNums(splits);
        int result = calculate(convertedNums);
        return result;
    }

    private int calculate(int[] convertedNums) {
        int result = 0;
        for (int i : convertedNums) {
            result += i;
        }
        return result;
    }

    private String[] splitExpression() {
        expression = expression.replace(COMMA, " ");
        expression = expression.replace(COLON, " ");
        if (CUSTOM_DELIMITER != null) expression = expression.replace(CUSTOM_DELIMITER, " ");
        String[] splits = expression.split(" ");
        return splits;
    }

    private void handleCustomDelimiter() {
        if (expression.contains(PREFIX) && expression.contains(SUFFIX)) {
            int index1 = expression.indexOf(PREFIX);
            int index2 = expression.indexOf(SUFFIX);
            CUSTOM_DELIMITER = expression.substring(index1 + PREFIX.length(), index2);
            expression = expression.substring(index2 + SUFFIX.length());
        }
    }

    private int[] convertToNums(String[] splits) {
        int[] nums = new int[splits.length];
        for (int i = 0; i < splits.length; i++) {
            if (splits[i].isEmpty()) continue;
            nums[i] = Integer.parseInt(splits[i]);
        }
        return nums;
    }
}
