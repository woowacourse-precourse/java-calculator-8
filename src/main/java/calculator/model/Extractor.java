package calculator.model;

public class Extractor {
    private static final String[] STANDARD_DELIMITERS = {",", ":"};
    private static final String CUSTOM_DELIMITER_START_POINT = "//";
    private static final String CUSTOM_DELIMITER_END_POINT = "\\n";
    private static final int DELIMITER_POSITION_INDEX = 0;
    private static final int EXPRESSION_POSITION_INDEX = 1;

    private String customDelimiter;

    public String returnExpression(String expression){
        if(hasCustomDelimiter(expression)){
            return decideCustomDelimiter(expression);
        }
        return expression;
    }

    public String decideCustomDelimiter(String expression){
        expression = expression.replace(CUSTOM_DELIMITER_START_POINT,"");
        String[] splitParts = expression.split(CUSTOM_DELIMITER_END_POINT);
        customDelimiter = splitParts[DELIMITER_POSITION_INDEX];
        return splitParts[EXPRESSION_POSITION_INDEX];
    }

    public boolean hasCustomDelimiter(String expression) {
        return expression.contains(CUSTOM_DELIMITER_START_POINT) && expression.contains(CUSTOM_DELIMITER_END_POINT);
    }
}
