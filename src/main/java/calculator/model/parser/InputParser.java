package calculator.model.parser;


import calculator.constant.CalculatorConstants;
import calculator.error.ErrorType;
import calculator.util.CalculatorUtil;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class InputParser {
    private final String separator;
    private final String content;

    private InputParser(Builder builder) {
        this.separator = builder.separator;
        this.content = builder.content;
    }

    public String getSeparator() {
        return separator;
    }

    public String getContent() {
        return content;
    }

    public List<BigDecimal> toBigDecimalNumbers() {
        if (content.isEmpty()) {
            return new ArrayList<>(0);
        }
        String[] result = CalculatorUtil.splitStringNum(content, separator);
        return CalculatorUtil.toBigDecimal(result);
    }

    public static class Builder {
        private String separator = CalculatorConstants.DEFAULT_SEPARATOR;
        private String content;


        public Builder from(String input) {
            this.content = input;

            if (input.startsWith(CalculatorConstants.CUSTOM_START)) {
                String[] parse = input.split(CalculatorConstants.CUSTOM_SPILT_STRING, 2);

                this.separator = parse[0].substring(CalculatorConstants.CUSTOM_START.length());
                this.content = parse[1].trim();

                if (separator.length() > CalculatorConstants.CUSTOM_SEPARATOR_SIZE || separator.isEmpty()) {
                    throw new IllegalArgumentException(ErrorType.INPUT_CUSTOM_SEPARATOR_SIZE_ERROR.getMessage());
                }
            }
            return this;
        }

        public InputParser build() {
            return new InputParser(this);
        }
    }
}
