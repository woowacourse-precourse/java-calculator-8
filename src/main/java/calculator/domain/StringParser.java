package calculator.domain;

import java.util.List;

public class StringParser {
    public ExtractedNumbers parse(String userInput) {

        Delimiters delimiters = Delimiters.createFrom(userInput);

        String numberPart = delimiters.getNumberPart(userInput);

        List<String> numberString = delimiters.extractNumberString(numberPart);

        if (isEmptyCase(numberString)) {
            return new ExtractedNumbers(List.of(0));
        }

        ExtractedNumbers extractedNumbers = getExtractedNumbers(numberString);

        return extractedNumbers;
    }

    private boolean isEmptyCase(List<String> numberString) {
        return numberString.size() == 1 && numberString.get(0).isEmpty();
    }

    private ExtractedNumbers getExtractedNumbers(List<String> numberString) {
        try {
            List<Integer> numberList = numberString.stream()
                    .map(Integer::parseInt)
                    .toList();

            if (numberList.isEmpty()) {
                return new ExtractedNumbers(List.of(0));
            }

            return new ExtractedNumbers(numberList);

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 문자가 남았습니다");
        }
    }
}
