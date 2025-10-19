package calculator.model.parser;


import calculator.util.CalculatorUtil;
import calculator.validate.InputValidate;
import java.math.BigDecimal;
import java.util.List;

public class InputCustomParser {
    private final String customSeparator;
    private final String content;

    public InputCustomParser(String input) {
        String[] parse = input.split("\n");
        this.customSeparator = parse[0].substring(2);
        this.content = parse[1].trim();
    }

    public String getCustomSeparator() {
        return customSeparator;
    }

    public String getContent() {
        return content;
    }

    public List<BigDecimal> toBigDecimalNumbers() {
        String[] result = CalculatorUtil.splitStringNum(content, customSeparator);
        return CalculatorUtil.toBigDecimal(result);
    }
}
