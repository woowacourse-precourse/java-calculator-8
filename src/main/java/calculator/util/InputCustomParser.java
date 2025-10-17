package calculator.util;

import calculator.constant.CalculatorConstants;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputCustomParser {
    Pattern pattern = Pattern.compile(CalculatorConstants.CUSTOM_SEPARATOR_REGEX);
    Matcher matcher;

    public InputCustomParser(String input) {
        this.matcher = pattern.matcher(input);
    }

    public String getCustomSeparator(String input) {
        return matcher.group(0);
    }

    public String getCustomInput(String input) {
        return matcher.group(1);
    }
}
