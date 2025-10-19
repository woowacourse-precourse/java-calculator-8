package calculator.model.parser;


import calculator.constant.CalculatorConstants;
import calculator.util.CalculatorUtil;
import calculator.validate.InputValidate;
import java.math.BigDecimal;
import java.util.List;

public class InputParser {
    private InputValidate inputValidate = new InputValidate();
    private String separator = CalculatorConstants.DEFAULT_SEPARATOR;
    private String content;

    public InputParser(String input) {
        this.content = input;

        if (inputValidate.isCustomForm(input)) {
            String[] parse = input.split("\\n");
            this.separator = parse[0].substring(2);
            this.content = parse[1].trim();
        }
    }

    public String getSeparator() {
        return separator;
    }

    public String getContent() {
        return content;
    }

    public List<BigDecimal> toBigDecimalNumbers() {
        String[] result = CalculatorUtil.splitStringNum(content, separator);
        return CalculatorUtil.toBigDecimal(result);
    }
}
