package calculator.model;

import calculator.validation.ValidationService;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Separator {
    private List<Character>  customDelimiters;
    private static final String BASIC_DELIMITERS = ",|:";
    private static final String CUSTOM_DELIMITER_START = "//";
    private static final String CUSTOM_DELIMITER_END = "\\n";
    private ValidationService validationService;

    public Separator(ValidationService validationService) {
        customDelimiters = new ArrayList<>();
        this.validationService = validationService;
    }

    public String[] separateInput(String input) {
        input = findCustomDelimiters(input);
        String [] values = separateWithAllDelimiters(input);
        return changeBlankToZero(values);
    }

    private String findCustomDelimiters (String input) {
        int startIndex = input.indexOf(CUSTOM_DELIMITER_START);

        while (startIndex!=-1) {
            startIndex+=CUSTOM_DELIMITER_START.length();
            int endIndex = input.indexOf(CUSTOM_DELIMITER_END);
            validationService.validateCustomDelimiter(input, startIndex, endIndex);

            Character newCustomDelimiter = input.charAt(startIndex);
            customDelimiters.add(newCustomDelimiter);

            input = input.replaceFirst(Pattern.quote(CUSTOM_DELIMITER_START),"");
            input = input.replaceFirst(Pattern.quote(CUSTOM_DELIMITER_END),"");

            startIndex = input.indexOf(CUSTOM_DELIMITER_START);
        }

        return input;
    }

    private String[] separateWithAllDelimiters(String input) {
        StringBuilder delimiterRegExp = new StringBuilder(BASIC_DELIMITERS);

        for (Character custom : customDelimiters) {
            delimiterRegExp.append("|").append(Pattern.quote(String.valueOf(custom)));
        }

        return input.split(delimiterRegExp.toString());
    }

    private String[] changeBlankToZero(String [] values) {
        for(int i=0; i<values.length; i++){
            if(values[i].isBlank()) {
                values[i]="0";
            }
        }

        return values;
    }

}
