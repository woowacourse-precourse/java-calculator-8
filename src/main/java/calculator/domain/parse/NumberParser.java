package calculator.domain.parse;

import calculator.domain.parse.dto.ParingResult;
import calculator.exception.error.ErrorMessage;
import java.util.Arrays;
import java.util.List;

public class NumberParser {

    public List<Integer> parse(ParingResult paringResult) {

        String numbersText = paringResult.text();
        String delimiter = paringResult.delimiterRegex();

        String[] numberParts = numbersText.split(delimiter);
        try {
            return Arrays.stream(numberParts)
                    .filter(s -> !s.isBlank())
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }
}
